package iuh.fit.khmt;

import java.util.*;

public class CourseList {

	    private int count = 0;
	    private Course[] courses;

	    public CourseList(int n) {
	        if (n <= 0) {
	            throw new IllegalArgumentException("Length of the array must be greater than 0.");
	        }
	        courses = new Course[n];
	    }

	    public boolean addCourse(Course c) {
	        if (existsCourse(c.getId())) {
	            System.out.println("Course ID already exists.");
	            return false;
	        }
	        if (count >= courses.length) {
	            System.out.println("Course list is full.");
	            return false;
	        }
	        courses[count++] = c;
	        return true;
	    }

	    private boolean existsCourse(String id) {
	        return searchCourseById(id) != null;
	    }

	    public boolean removeCourse(String id) {
	        for (int i = 0; i < count; i++) {
	            if (courses[i].getId().equalsIgnoreCase(id)) {
	                for (int j = i; j < count - 1; j++) {
	                    courses[j] = courses[j + 1];
	                }
	                courses[--count] = null;
	                return true;
	            }
	        }
	        System.out.println("Course not found.");
	        return false;
	    }

	    public Course[] searchCourse(String id) {
	        return searchCourseById(id);
	    }

	    public Course[] searchCourseByDepartment(String dept) {
	        return Arrays.stream(courses, 0, count)
	                .filter(c -> c.getDepartment().equalsIgnoreCase(dept))
	                .toArray(Course[]::new);
	    }

	    public Course[] searchCourseById(String id) {
	        for (int i = 0; i < count; i++) {
	            if (courses[i].getId().equalsIgnoreCase(id)) {
	                return new Course[]{courses[i]};
	            }
	        }
	        return new Course[0];
	    }

	    public Course[] sortCourses() {
	        Course[] sorted = getCourses();
	        Arrays.sort(sorted, Comparator.comparing(Course::getTitle));
	        return sorted;
	    }

	    public Course[] findMaxCreditCourses() {
	        int max = Arrays.stream(courses, 0, count)
	                .mapToInt(Course::getCredit)
	                .max()
	                .orElse(0);

	        return Arrays.stream(courses, 0, count)
	                .filter(c -> c.getCredit() == max)
	                .toArray(Course[]::new);
	    }

	    public String findDepartmentWithMostCourses() {
	        Map<String, Integer> map = new HashMap<>();
	        for (int i = 0; i < count; i++) {
	            String dept = courses[i].getDepartment();
	            map.put(dept, map.getOrDefault(dept, 0) + 1);
	        }

	        return map.entrySet().stream()
	                .max(Map.Entry.comparingByValue())
	                .map(Map.Entry::getKey)
	                .orElse(null);
	    }

	    public Course[] getCourses() {
	        return Arrays.copyOf(courses, count);
	    
	}
}