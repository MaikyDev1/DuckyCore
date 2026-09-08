# DuckyCore
A library used mainly in DuckySoftware products. Its build to be light and simple.

You can get it using JitPack

[![](https://jitpack.io/v/MaikyDev1/DuckyCore.svg)](https://jitpack.io/#MaikyDev1/DuckyCore)

> [!CAUTION]
> Please use with caution, the library is in early alpha; bugs and vulnerabilities may exist.

## Json

DuckyJson engine is a light implementation of a JSON parser and builder.

#### Known issues/Missing features
- [ ] JSON parser is not supporting new-lines yet
- [ ] JSON string to OBJECT is not yet implemented
- [ ] Object to JSON String is not yet implemented
- [ ] Bad error handling

### String to JSON

```java
String json = "{\"id\":123,\"bigId\":1234567890123,\"price\":19.99,\"active\":true,\"deleted\":false,\"name\":\"John\",\"empty\":null,\"tags\":[\"java\",\"json\"],\"address\":{\"city\":\"Bucharest\",\"zip\":12345}}";
JsonObject object = DuckyJson.toJsonObject(json);
```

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
// Example of chaining the objects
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

## YAML _(Documentation is WIP)_