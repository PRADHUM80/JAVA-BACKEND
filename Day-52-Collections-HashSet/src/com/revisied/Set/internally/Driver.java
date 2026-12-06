package com.revisied.Set.internally;

import java.util.HashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args) 
	{
		
		Set<String> set = new HashSet<String>(); //7
		
		set.add("BLR");
		set.add("Delhi");
		set.add("Mumbai");
		set.add("Hydrabad");
		set.add("Ahmedabad");
		set.add("Mysore");
		set.add("Ahmedabad");
		
		System.out.println(set); // [Ahmedabad, Delhi, BLR, Hydrabad, Mumbai, Mysore]

		/**
		 * why unorder --?
		 * Step 1 : Calculate The HashCode For The Elements BLR
		 * Step2 : Indentify The Bucket Index.
		 * Step 3 : Hash & (Cap -1).
		 * 
		 * hashCollision..
		 */

		int capacity = 16;
		for(String key : set)
		{
			int hash = key.hashCode();
			int spreadHash = hash ^ (hash >>> 16);
			int index = spreadHash & (capacity - 1);
			System.out.println(key + " " + hash + " " + index);
		}
		
		
		/**
		 * Yeh code `Employee` objects ko compare karne ke liye use hota hai.

```java
@Override
public boolean equals(Object obj)
```

`equals()` check karta hai ki do employees ka data same hai ya nahi.

### 1. Same object check

```java
if (this == obj) {
    return true;
}
```

- `this` = current employee
- `obj` = jis object se compare kar rahe hain

Agar dono same object hain, to direct `true`.

### 2. Class check

```java
if (!(obj instanceof Employee)) {
    return false;
}
```

Agar `obj` `Employee` object nahi hai, to comparison false.

### 3. Type conversion

```java
Employee e = (Employee) obj;
```

`Object` ko `Employee` mein convert kar rahe hain, taaki `id` aur `name` access kar saken.

### 4. Data comparison

```java
return this.id == e.id
    && this.name.equals(e.name);
```

Compare hota hai:

```text
id same AND name same
```

- `id` `int` hai, isliye `==`
- `name` `String` hai, isliye `.equals()`

Dono same honge to `true`, warna `false`.

### 5. `hashCode()`

```java
@Override
public int hashCode() {
    return 200;
}
```

Har `Employee` ka hash code `200` hoga. Isliye sabhi employees same bucket mein jaayenge.

Phir `HashSet` `equals()` se check karega:

```text
Same hash code + equals true → duplicate
Same hash code + equals false → separate object
```

Note: Real program mein hamesha `200` return karna performance ke liye achha nahi hai. Better:

```java
@Override
public int hashCode() {
    return Objects.hash(id, name);
}
```
		 */
		
	}

}
