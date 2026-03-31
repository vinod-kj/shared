package com.ybl.ypp.shared.service;

import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.*;  
import java.io.*; 
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Iterator;

@Service
public class DataMaskingUsingFunctionShared {
	
    private final Logger log = LoggerFactory.getLogger(DataMaskingUsingFunctionShared.class);

	private ResourceBundle rd;
	private List<Pattern> rxs = new ArrayList<>();
	private String broadRegexString;
	private String broadRegexJson;
	private  Pattern broadPatternJson;
	private  Pattern broadPattern;
	private  Pattern ptr;

	public DataMaskingUsingFunctionShared() {
		this.rd = ResourceBundle.getBundle("masking");
		this.broadRegexString  = keyToRegex(rd.keySet());
		this.broadRegexJson = keyToRegexJson(rd.keySet());
		this.broadPatternJson = Pattern.compile(broadRegexJson);
		this.broadPattern = Pattern.compile(broadRegexString);
		this.ptr = Pattern.compile(",");
		for(String language : this.rd.keySet()) {
			this.rxs.add(Pattern.compile(createRegex(language)));
		}
	}


	public Object[] maskMessage(String[] keys,Object... variable) throws IOException {
		for(int i = 0; i < keys.length; i++) {
			variable[i]=variable[i].toString().replaceAll(rd.getString(keys[i].toUpperCase()), "*");

		}
		return  variable;

	}

	public Object maskObjectJson(Object r) {
		//	ResourceBundle rd = ResourceBundle.getBundle("masking");
		Set<String> d = rd.keySet();
		String[] strArray = null;  
		//Pattern ptr = Pattern.compile(",");
		strArray = ptr.split(r.toString()); 

		for (int i = 0; i< strArray.length; i++){
			String[] res = strArray[i].split(":");
			for(String language : d) {
				if(res[0].toUpperCase().startsWith("\""+language)) {

					String value= res[1].substring(1, res[1].length()-2);

					res[1]=res[1].replaceAll(value, value.replaceAll(rd.getString(language.toUpperCase()), "*"));

					strArray[i] = strArray[i].replaceAll(strArray[i], res[0]+":"+res[1]);

				}else if(res[0].toUpperCase().startsWith("{\""+language)) {
					String value= res[1].substring(1, res[1].length()-2);
					String valueMask = value.replaceAll(rd.getString(language.toUpperCase()), "*");
					strArray[i] = strArray[i].replaceAll(value, valueMask);
				}
			}
		}
		String result = String.join(",", strArray);
		return result;
	}
	/*****masking preexiting logs******/
	//to do revist during code cleanup

	public String removeSpaces(String group) {
		if(group.contains(" ")) {
			String res = group.replaceAll("\\s", "_");
			return res;
		}
		return group;

	}
	public boolean isValid(String json) {
		try {
			new JSONObject(json);
		} catch (JSONException e) {
			try {
				new JSONArray(json);
			} catch (JSONException ne) {
				return false;
			}
		}
		return true;
	}
	public Object jsonMasking(String sensitiveObj) {
		StringBuilder b = new StringBuilder(sensitiveObj);
		//Pattern broadPattern = Pattern.compile(broadRegexJson);
	try {
		Matcher broadMatcher = broadPatternJson.matcher(sensitiveObj);
		if(broadMatcher.find()) {
			for (Pattern rx : rxs) {
				Matcher matcher = rx.matcher(sensitiveObj);
				if (matcher.find()) {
					try {
					int firstIndex =sensitiveObj.indexOf(":\"",matcher.end());
					int lastIndex =sensitiveObj.indexOf("\"",firstIndex+2);
					String sensitiveData=sensitiveObj.substring(firstIndex+2, lastIndex) ;

					StringBuilder sb = new StringBuilder( b.toString().replace(sensitiveData,sensitiveData.replaceAll(rd.getString(removeSpaces(matcher.group()).toUpperCase()), "*")));
					b=sb;
					}catch (Exception e) {
						log.info("Key to find masking node pattern {}", matcher.group().toUpperCase());
						log.error("Exception {}:", e.getMessage(), e);
						return b.toString();
					}
				}


			}
		}
			return b.toString();

		}catch (Exception e) {
			log.error("Exception {}:", e.getMessage(), e);
			return b.toString();
		}
	}



	public  String info(String format,Object... obj) throws Exception {

		String message = formatLogMessage(format,obj);
		// Pattern broadPattern = Pattern.compile(broadRegexString);
		
	 StringBuilder b = new StringBuilder(message);
	 boolean isMixFlag = false;
    try {
    	isMixFlag = isMixedLog(obj);
    	Matcher broadMatcher = broadPattern.matcher(message);
		if(broadMatcher.find()) {
			for (Pattern rx : rxs) {
				Matcher matcher = rx.matcher(message);
				if (matcher.find()) {
					int firstIndex =message.indexOf("{",matcher.end());
					int lastIndex =message.indexOf("}",matcher.end());
					if(firstIndex >= 0 && lastIndex>=0 && lastIndex >= firstIndex ) {
						try {
						String sensitiveData=message.substring(firstIndex+1, lastIndex) ;
						StringBuilder sb = new StringBuilder( b.toString().replace("{"+sensitiveData+"}",sensitiveData.replaceAll(rd.getString(removeSpaces(matcher.group()).toUpperCase()), "*")));
						b=sb;
						}catch (Exception e) {
							log.info("Key to find masking node pattern {}", matcher.group().toUpperCase());
							// TODO: handle exception
							log.error("Exception {}:", e.getMessage(), e);
							 //return b.toString().replace("{", "").replace("}", "");
							return isMixFlag ? b.toString() : b.toString().replace("{", "").replace("}", "");
						}
					}
				}
			}

		}
		//return b.toString().replace("{", "").replace("}", "");
		return isMixFlag ? b.toString() : b.toString().replace("{", "").replace("}", "");

      }catch (Exception e) {
		log.error("Exception {}:", e.getMessage(), e);
		return isMixFlag ? b.toString() : b.toString().replace("{", "").replace("}", "");
	  }

	}


	public static StringBuilder addChar(String str, String ch, int position)  throws Exception {
		StringBuilder sb = new StringBuilder(str);
		sb.insert(position, ch);
		return sb;
	}

	public static String logToString(String message,Object... obj)  throws Exception {
		//getting total Occurrences of '{'
		long cnt = message.codePoints().filter(ch -> ch == '{').count();

		StringBuilder sb = new StringBuilder();

		if(cnt==1) {
			int firstIndex = message.indexOf("{");
			sb.append(addChar(message,obj[0]!=null ? obj[0].toString() :null,firstIndex+1));
			return sb.toString();
		}
		else if(cnt>1) {
			int firstIndex = message.indexOf("{");
			sb = addChar(message,obj[0]!=null ? obj[0].toString() :null,firstIndex+1 );
			int counter = 1;

			while(counter<=cnt-1) {
				int index =  sb.indexOf("{",firstIndex+counter); 
				int temp =index+1;
				sb=addChar(sb.toString(),obj[counter]!=null ? obj[counter].toString() :null,index+1);
				counter = counter+1;
				firstIndex = index;
			}
			return sb.toString();  
		}



		return message;

	}

	public static String createRegex(String s) {
		StringBuilder b = new StringBuilder();
		for(int i=0; i<s.length(); ++i) {
			char ch = s.charAt(i);
			if ("\\.^$|?*+[]{}()".indexOf(ch) != -1)
				b.append('\\').append(ch);
			else if (Character.isLetter(ch))
				b.append("["+Character.toUpperCase(ch)+Character.toLowerCase(ch)+"]");
			else if (Character.isDigit(ch))
				b.append("\\d");
			else if(Character.compare(ch, '_')==0)
				b.append("[ |_]*");
			else
				b.append(ch);
		}
		return b.toString();
	}

	public static String keyToRegex(Set<String> d) {
		StringBuilder broadRegex = new StringBuilder();
		for(String language : d) {
			broadRegex.append(createRegex(language)+"[-]?([ a-z]*[-]?[{]?(.[a-zA-Z0-9@.]*)[}])|");
		}
		return broadRegex.toString().substring(0, broadRegex.toString().length() - 1);
	}

	public static String keyToRegexJson(Set<String> d) {
		StringBuilder broadRegex = new StringBuilder();
		for(String language : d) {
			broadRegex.append("[{|,][\"]"+createRegex(language)+"[-]?([ a-zA-Z0-9]*)[\"]|");
		}
		return broadRegex.toString().substring(0, broadRegex.toString().length() - 1);
	}


	public  String getDemo() {
		/* try {
     return getPropValues();
    }catch(Exception e) {
    	System.out.println("Exception: " + e);
    }
		// ResourceBundle rd =ResourceBundle.getBundle("foo1");
		 //return rd.getString("pan");
    return null;*/
		ResourceBundle rd = ResourceBundle.getBundle("masking");
		return rd.getString("PAN");
	}

	/************************************** custom masking complex json***************************************************************/

	public String customJsonMasking(String jsonStr,Object... keys) {
    	JSONObject inputJSONOBject = new JSONObject(jsonStr);
    	String strRet = jsonStr;
    	try {
        for(int i = 0; i < keys.length; i++) {
        	String maskingRegex = rd.getString(keys[i].toString().toUpperCase());
         strRet = customJsonMaskingDriver(inputJSONOBject, keys[i].toString(),maskingRegex);
        }
       
    	}catch (Exception e) {
			// TODO: handle exception
    		 return strRet;
		}
    	 return strRet;
    }
	public String customJsonMaskingDriver(JSONObject json, String key, String maskingRegex) throws Exception{
		Map<String, String> strRet = getKey(json, key,maskingRegex);	
		if(null!= strRet && !strRet.isEmpty()) {
			return json.toString().replace(strRet.get("orginal"), strRet.get("masked"));
		}
		return json.toString();
	}

	public  Map<String, String>  getKey(JSONObject json, String key,String maskingRegex) throws Exception{
		JSONObject jsonOriginal = json;
		Map<String, String> strRes = new HashMap<String,String>();  ;
		boolean exists = json.has(key);
		Iterator < ? > keys;
		String nextKeys;
		if (!exists) {
			keys = json.keys();
			while (keys.hasNext()) {
				nextKeys = (String) keys.next();
				try {
					if (json.get(nextKeys) instanceof JSONObject) {
						if (exists == false) {
							return getKey(json.getJSONObject(nextKeys), key,maskingRegex);
						}
					} else if (json.get(nextKeys) instanceof JSONArray) {
						JSONArray jsonarray = json.getJSONArray(nextKeys);
						for (int i = 0; i < jsonarray.length(); i++) {
							String jsonarrayString = jsonarray.get(i).toString();
							JSONObject innerJSOn = new JSONObject(jsonarrayString);
							if (exists == false) {
								return	getKey(innerJSOn, key,maskingRegex);
							}
						}
					}
				} catch (Exception e) {

				}
			}
		} else {
			strRes = parseObject(json, key,jsonOriginal,maskingRegex);
			return strRes;
		}
		return strRes;
	}

	public  Map<String, String> parseObject(JSONObject json, String key, JSONObject jsonOriginal,String maskingRegex) throws Exception {
		Map<String,String> map=new HashMap<String,String>();
		map.put("orginal", json.toString());
		String returnStr = null;
		Object item = json.get(key);
		if (item instanceof JSONArray)
		{
			// it's an array
			JSONArray urlArray = (JSONArray) item;
			for (int i=0; i < urlArray.length(); i++){
				urlArray.put(i, urlArray.get(i).toString().replaceAll(maskingRegex, "*"));

			}
			returnStr =jsonOriginal.toString().replace(json.get(key).toString(), urlArray.toString());
			map.put("masked", returnStr);
			return map;

		}
		else
		{
			// if you know it's either an array or an object, then it's an object
			returnStr =jsonOriginal.toString().replace(json.get(key).toString(), item.toString().replaceAll(maskingRegex, "*"));
			map.put("masked", returnStr);
			return map;
		}

	}

	/********************************************** json complex***********************************************************/

//	public String maskSensitiveFieldsJsonComplex(String json, String... sensitiveFields) {
//		try {
//			// Parse the JSON string
//			JSONObject jsonObject = new JSONObject(json);
//
//			// Recursively traverse the JSON object to mask sensitive fields
//			maskFields(jsonObject, sensitiveFields);
//
//			// Convert the JSONObject back to a JSON string
//			return jsonObject.toString();
//		} catch (Exception e) {
//			e.printStackTrace();
//			return json; 
//		}
//	}

//	private void maskFields(JSONObject jsonObject, String[] sensitiveFields) throws Exception{
//		Iterator<String> keys = jsonObject.keys();
//		while (keys.hasNext()) {
//			String key = keys.next();
//			Object value = jsonObject.get(key);
//
//			if (value instanceof JSONObject) {
//				// Recursively process nested JSON object
//				maskFields((JSONObject) value, sensitiveFields);
//			} else if (value instanceof JSONArray) {
//				// Process JSON array
//				JSONArray array = (JSONArray) value;
//				for (int i = 0; i < array.length(); i++) {
//					Object arrayItem = array.get(i);
//					if (arrayItem instanceof JSONObject) {
//						maskFields((JSONObject) arrayItem, sensitiveFields);
//					}
//				}
//			} else if (value instanceof String && isSensitiveField(key, sensitiveFields)) {
//				// Mask sensitive fields
//				String maskedValue = maskValue((String) value, key);
//				jsonObject.put(key, maskedValue);
//			}
//			// Add conditions for other types as needed
//		}
//	}
//
//	private boolean isSensitiveField(String key, String[] sensitiveFields) throws Exception{
//		for (String field : sensitiveFields) {
//			if (key.equalsIgnoreCase(field)) {
//				return true;
//			}
//		}
//		return false;
//	}
//
//	private String maskValue(String value, String key) throws Exception{
//		// Check if the value is null or empty
//		if (value == null || value.isEmpty()) {
//			return "";
//		}
//		String maskingRegex = rd.getString(key.toUpperCase());
//		// Replace all matched characters with "*"
//		return value.replaceAll(maskingRegex, "*");
//	}

	/********************************************** json complex***********************************************************/
	
    public String maskSensitiveFieldsJsonComplex(String json, String... sensitiveFields) {
   	 try {
   		 // Parse the JSON string
   		 JSONObject jsonObject = new JSONObject(json);

   		 // Recursively traverse the JSON object to mask sensitive fields
   		 maskFields(jsonObject, sensitiveFields);

   		 // Convert the JSONObject back to a JSON string
   		 return jsonObject.toString();
   	 } catch (Exception e) {
   		 e.printStackTrace();
   		 return json; 
   	 }
    }

    private void maskFields(JSONObject jsonObject, String[] sensitiveFields) throws Exception{
   	 Iterator<String> keys = jsonObject.keys();
   	 while (keys.hasNext()) {
   		 String key = keys.next();
   		 Object value = jsonObject.get(key);

   		 if (value instanceof JSONObject) {
   			 // Recursively process nested JSON object
   			 maskFields((JSONObject) value, sensitiveFields);
   		 } else if (value instanceof JSONArray) {
   			 // Process JSON array
   			 JSONArray array = (JSONArray) value;
   			 for (int i = 0; i < array.length(); i++) {
   				 Object arrayItem = array.get(i);
   				 if (arrayItem instanceof JSONObject) {
   					 maskFields((JSONObject) arrayItem, sensitiveFields);
   				 }
   			 }
   		 } else if (value instanceof String && isSensitiveField(key, sensitiveFields)) {
   			 // Mask sensitive fields
   			 String maskedValue = maskValue((String) value, key);
   			 jsonObject.put(key, maskedValue);
   		 }
   		 // Add conditions for other types as needed
   	 }
    }

    private boolean isSensitiveField(String key, String[] sensitiveFields) throws Exception{
   	 for (String field : sensitiveFields) {
   		 if (key.equalsIgnoreCase(field)) {
   			 return true;
   		 }
   	 }
   	 return false;
    }

    private String maskValue(String value, String key) throws Exception{
		// Check if the value is null or empty
		if (value == null || value.isEmpty()) {
			return "";
		}
		String maskingRegex = rd.getString(key.toUpperCase());
		// Replace all matched characters with "*"
		return value.replaceAll(maskingRegex, "*");
	}
    
    
    public static String formatLogMessage(String message, Object... args) {
        for (Object arg : args) {
            message = message.replaceFirst("\\{\\}", Matcher.quoteReplacement(arg != null ? "{" + arg.toString() + "}" : "{Missing parameter while invoking log component}"));
        }
        return message;
    }
    
    public boolean isMixedLog(Object... args) {
   	 for (Object arg : args) {
   		 if(arg != null && isValid(arg.toString())) 
   			 return true ;
   	 }
   	 return false;
    }
}