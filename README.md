# DuckyCore
A library used mainly in DuckySoftware products. Its build to be light, fast and simple.

You can get it using JitPack

[![](https://jitpack.io/v/MaikyDev1/DuckyCore.svg)](https://jitpack.io/#MaikyDev1/DuckyCore)

> [!CAUTION]
> Please use with caution, the library is in early alpha; bugs and vulnerabilities may exist.

## Json

DuckyJson engine is a light implementation of a JSON parser and builder.

### String to JSON Object

```java
import net.maikydev.duckycore.data.json.DuckyJson;
import net.maikydev.duckycore.data.json.objects.JsonObject;

String json = "{\"id\":123,\"long\":1234567890123,\"price\":19.99,\"active\":true,\"deleted\":false,\"name\":\"John\",\"empty\":null,\"tags\":[\"java\",\"json\"],\"address\":{\"city\":\"Focsani\",\"zip\":12345}}";
JsonObject object = DuckyJson.toJsonObject(json);
```

### String to JSON Array

```java
import net.maikydev.duckycore.data.json.DuckyJson;
import net.maikydev.duckycore.data.json.objects.JsonArray;

String json = "[\"Romania\", \"Greece\", \"Italy\"]";
JsonArray array = DuckyJson.toJsonArray();
```

### *(NEW)* Object to JSON String

```java
import net.maikydev.duckycore.data.json.annotations.JsonParameter;

public class Location {
    @IgnoreParameter
    private boolean validated;
    private String name;
    private String city;
    @JsonParameter("country_name")
    private String country;

    // Constructor
}
```

```java
import net.maikydev.duckycore.data.json.DuckyJson;
import net.maikydev.duckycore.data.json.objects.JsonObject;

Location location = new Location("My Location", "Focsani", "Romania");
JsonObject object = DuckyJson.toJsonObject(location);
// Object: {"name": "My Location", "city": "Focsani", "country_name": "Romania"}
```
> We are caching objects class as metadata to reduce the numbers of repeated
> class inspection.

### *(NEW)* Object from Json

```java
import net.maikydev.duckycore.data.json.annotations.JsonParameter;

public class Location {
    @IgnoreParameter
    private boolean validated;
    private String name;
    private String city;
    @JsonParameter("country_name")
    private String country;

    // Constructor
}
```
```java
import net.maikydev.duckycore.data.json.DuckyJson;
import net.maikydev.duckycore.data.json.objects.JsonObject;

JsonObject json = JsonObject.build().add("name", "My nice home")
        .add("city", "Focsani").add("country_name", "Romania");
Location location = DuckyJson.fromJsonToObject(json, Location.class);
```
> We are caching objects class as metadata to reduce the numbers of repeated
> class inspection.

### Create a JSON object

```java
// Example of chaining the objects
JsonObject object = JsonObject.build().add("id", 123)
                .add("test", JsonObject.build().add("inside_test", true))
                .add("array", JsonArray.build().add("dog", "cat"));
// An object can simply add a new object/array
JsonObject insideArray = object.addArray("array2").add(1,2,3,4);
JsonObject insideObject = object.addObject("example").add("empty", null);
```

### JSON Object to string
```java
JsonObject object = ...;
System.out.println(object.toString());
System.out.println(object);
```

### Finding values in Json Objects
We are using methods for specific types. The way you search is recursivly using dots
for example `"test.email"` this will find inside of test object, email entry.

**If the key is not found it will return a null.**

```java
// Example of chaining the objects
JsonObject object = ...;
String email = object.findString("test.email");
JsonObject jo = object.findObject("test");
```

### Finding methods
```java
object.findString(String key);
object.findBoolean(String key);
object.findInteger(String key);
object.findDouble(String key);
object.findLong(String key);
object.findObject(String key);
object.findArray(String key);
object.findKey(String key); // It will return the JsonValue object
```
If the key was not found it will return *null*
## YAML _(Documentation is WIP)_