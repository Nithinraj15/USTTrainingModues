import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.Objects;

class Task {
	private String id;
	private String description;
	private String status; // e.g., "PENDING", "IN_PROGRESS", "COMPLETED"

	public Task(String id, String description, String status) {
		this.id = id;
        this.description = description;
        this.status = status;
	}

	public String getId() {
		return id;
	}

	public String getDescription() {
		return description;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public boolean equals(Object o) {
		if(this == o) return true;
        if(this == null || getClass() != o.getClass()) return false;
        Task tasks = (Task) o;
		return Objects.equals(id, tasks.id);
	}

	@Override
	public int hashCode() {
		// Your code here
		return Objects.hash(id);
	}
}

class Project {
	private String projectId;
	private String name;
	private Set<Task> tasks;

	public Project(String projectId, String name) {
		this.projectId = projectId;
        this.name = name;
	}

	public String getProjectId() {
		return projectId;
	}

	public String getName() {
		return name;
	}

	public Set<Task> getTasks() {
		
		return new HashSet<>();
	}

	public Optional<Task> getTaskById(String taskId) {
		Optional<Task> result = Optional.empty();
		for(Task t: tasks){
            if(t.getId().equals(taskId)){
                result = Optional.of(t);
            }
        }
		return result;
	}

	public boolean addTask(Task task) {
		return tasks.add(task);
	}

	public boolean removeTask(String taskId) {
		if(tasks.contains(taskId)){
            return tasks.remove(taskId);
        }
		return false;
	}

	@Override
	public boolean equals(Object o) {
		if(this == o) return true;
        if(this == null || getClass() != o.getClass()) return false;
        Project pro = (Project) o;
		return Objects.equals(projectId, pro.projectId);
	}

	@Override
	public int hashCode() {
		// Your code here
		return Objects.hash(projectId);
	}
}

public class ProjectManagementSystem {
	private Set<Project> projects;

	public ProjectManagementSystem() {
		this.projects = new HashSet<>();
	}

	public boolean addProject(Project project) {
		// Your code here
		return projects.add(project);
	}

	public boolean removeProject(String projectId) {
		if(projects.contains(projectId)){
            return projects.remove(projectId);
        }
		return false;
	}

	public boolean addTaskToProject(String projectId, Task task) {
		
		projects.putIfAbsent(projectId, new HashSet<>());
        Set<Task> tasks = projectTasks.get(projectId);

        if (tasks.contains(task)) {
            return false;
        }

        tasks.add(task);
        return true;
	}

	public boolean updateTaskStatus(String projectId, String taskId, String newStatus) {
		// Your code here
		return false;
	}

	public Set<Task> getProjectTasks(String projectId) {
		// Your code here
		return new HashSet<>();
	}
}