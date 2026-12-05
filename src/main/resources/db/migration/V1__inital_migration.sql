CREATE TABLE
    users (
        id BIGINT NOT NULL AUTO_INCREMENT,
        email VARCHAR(100) NOT NULL,
        password_hash VARCHAR(255) NOT NULL,
        name VARCHAR(100) NOT NULL,
        role VARCHAR(50) NOT NULL DEFAULT 'VIEWER',
        is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
        deleted_at TIMESTAMP NULL,
        created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
        updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
        CONSTRAINT pk_users PRIMARY KEY (id),
        CONSTRAINT uq_users_email UNIQUE (email)
    );

CREATE TABLE
    projects (
        id BIGINT NOT NULL AUTO_INCREMENT,
        name VARCHAR(100) NOT NULL,
        description TEXT,
        owner_id BIGINT NOT NULL,
        is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
        deleted_at TIMESTAMP NULL,
        created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
        updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
        CONSTRAINT pk_projects PRIMARY KEY (id),
        CONSTRAINT fk_projects_owner FOREIGN KEY (owner_id) REFERENCES users (id)
    );

CREATE TABLE
    sprints (
        id BIGINT NOT NULL AUTO_INCREMENT,
        project_id BIGINT NOT NULL,
        name VARCHAR(100) NOT NULL,
        start_date DATE,
        end_date DATE,
        status VARCHAR(20) NOT NULL DEFAULT 'PLANNED',
        is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
        deleted_at TIMESTAMP NULL,
        created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
        updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
        CONSTRAINT pk_sprints PRIMARY KEY (id),
        CONSTRAINT fk_sprints_project FOREIGN KEY (project_id) REFERENCES projects (id)
    );

CREATE TABLE
    project_members (
        id BIGINT NOT NULL AUTO_INCREMENT,
        project_id BIGINT NOT NULL,
        user_id BIGINT NOT NULL,
        role VARCHAR(20) NOT NULL DEFAULT 'MEMBER',
        is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
        deleted_at TIMESTAMP NULL,
        joined_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
        CONSTRAINT pk_project_members PRIMARY KEY (id),
        CONSTRAINT fk_project_members_project FOREIGN KEY (project_id) REFERENCES projects (id),
        CONSTRAINT fk_project_members_user FOREIGN KEY (user_id) REFERENCES users (id),
        CONSTRAINT uq_project_members_user_id UNIQUE (project_id, user_id)
    );

CREATE TABLE
    issues (
        id BIGINT NOT NULL AUTO_INCREMENT,
        title VARCHAR(255) NOT NULL,
        description TEXT,
        status VARCHAR(20) NOT NULL DEFAULT 'TODO',
        priority VARCHAR(20) NOT NULL DEFAULT 'LOW',
        type VARCHAR(20) NOT NULL DEFAULT 'TASK',
        project_id BIGINT,
        reporter_id BIGINT NOT NULL,
        owner_id BIGINT,
        assignee_id BIGINT,
        sprint_id BIGINT,
        is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
        deleted_at TIMESTAMP NULL,
        created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
        updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
        CONSTRAINT pk_issues PRIMARY KEY (id),
        CONSTRAINT fk_issues_project FOREIGN KEY (project_id) REFERENCES projects (id),
        CONSTRAINT fk_issues_reporter FOREIGN KEY (reporter_id) REFERENCES users (id),
        CONSTRAINT fk_issues_owner FOREIGN KEY (owner_id) REFERENCES users (id),
        CONSTRAINT fk_issues_assignee FOREIGN KEY (assignee_id) REFERENCES users (id),
        CONSTRAINT fk_issues_sprint FOREIGN KEY (sprint_id) REFERENCES sprints (id)
    );

CREATE TABLE
    comments (
        id BIGINT NOT NULL AUTO_INCREMENT,
        issue_id BIGINT NOT NULL,
        author_id BIGINT NOT NULL,
        message TEXT NOT NULL,
        is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
        deleted_at TIMESTAMP NULL,
        created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
        updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
        CONSTRAINT pk_comments PRIMARY KEY (id),
        CONSTRAINT fk_comments_issue FOREIGN KEY (issue_id) REFERENCES issues (id),
        CONSTRAINT fk_comments_author FOREIGN KEY (author_id) REFERENCES users (id)
    );