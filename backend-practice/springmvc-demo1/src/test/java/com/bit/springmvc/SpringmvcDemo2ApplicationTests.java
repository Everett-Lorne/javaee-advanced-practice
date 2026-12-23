package com.bit.springmvc;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringmvcDemo2ApplicationTests {

	@Test
	void contextLoads() throws JsonProcessingException {
		ObjectMapper objectMapper = new ObjectMapper();
		//对象转JSON
		Person person = new Person();
		person.setAge(17);
		person.setGender(1);
		person.setEmail("aa@126.com");
		person.setName("zhangsan");
		String json = objectMapper.writeValueAsString(person);
		System.out.println(json);

		//JSON转对象
		String jsonStr1 = "{\"name\":\"zhangsan\",\"age\":17,\"gender\":1,\"email\":\"aa@126.com\"}";
		String jsonStr2 = "{\"name\":\"zhangsan\",\"age\":17,\"gender\":1,\"email\":\"aa@126.com\"}";
		Person person1 = objectMapper.readValue(jsonStr1,Person.class);
		Person person2 = objectMapper.readValue(jsonStr2,Person.class);
		System.out.println(person2.toString());
		System.out.println(person1.toString());

	}

	@Test
	void contextLoads2() {
	}

	@Test
	void contextLoads3() {
	}

	public static void main(String[] args) {

	}
}
