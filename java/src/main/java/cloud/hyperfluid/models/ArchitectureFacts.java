// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The architecture at one commit.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArchitectureFacts {
    @JsonProperty("commit_sha")
    private String commitSha;

    @JsonProperty("databases")
    private List<ArchDatabase> databases;

    @JsonProperty("issues")
    private List<String> issues;

    @JsonProperty("links")
    private List<ArchLink> links;

    @JsonProperty("migrations")
    private List<MigrationFile> migrations;

    @JsonProperty("parts")
    private List<ArchPart> parts;

    @JsonProperty("resources")
    private List<ArchResource> resources;

    @JsonProperty("volumes")
    private List<ArchVolume> volumes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArchitectureFacts() {}

    private ArchitectureFacts(Builder builder) {
        this.commitSha = builder.commitSha;
        this.databases = Utils.copyList(builder.databases);
        this.issues = Utils.copyList(builder.issues);
        this.links = Utils.copyList(builder.links);
        this.migrations = Utils.copyList(builder.migrations);
        this.parts = Utils.copyList(builder.parts);
        this.resources = Utils.copyList(builder.resources);
        this.volumes = Utils.copyList(builder.volumes);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArchitectureFacts}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.commitSha = commitSha;
        builder.databases = Utils.mutableList(databases);
        builder.issues = Utils.mutableList(issues);
        builder.links = Utils.mutableList(links);
        builder.migrations = Utils.mutableList(migrations);
        builder.parts = Utils.mutableList(parts);
        builder.resources = Utils.mutableList(resources);
        builder.volumes = Utils.mutableList(volumes);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code commit_sha} property.
     *
     * @return the value, never null
     */
    public String commitSha() {
        return Utils.required(commitSha, "commit_sha");
    }

    /**
     * The {@code databases} property.
     *
     * @return the value, never null
     */
    public List<ArchDatabase> databases() {
        return Utils.required(databases, "databases");
    }

    /**
     * What could not be read: shown, never a reason to hide the rest.
     *
     * @return the value, never null
     */
    public List<String> issues() {
        return Utils.required(issues, "issues");
    }

    /**
     * The {@code links} property.
     *
     * @return the value, never null
     */
    public List<ArchLink> links() {
        return Utils.required(links, "links");
    }

    /**
     * Every migration file, in the order the app applies them.
     *
     * @return the value, never null
     */
    public List<MigrationFile> migrations() {
        return Utils.required(migrations, "migrations");
    }

    /**
     * The {@code parts} property.
     *
     * @return the value, never null
     */
    public List<ArchPart> parts() {
        return Utils.required(parts, "parts");
    }

    /**
     * The {@code resources} property.
     *
     * @return the value, never null
     */
    public List<ArchResource> resources() {
        return Utils.required(resources, "resources");
    }

    /**
     * The {@code volumes} property.
     *
     * @return the value, never null
     */
    public List<ArchVolume> volumes() {
        return Utils.required(volumes, "volumes");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ArchitectureFacts that = (ArchitectureFacts) o;
        return Objects.equals(commitSha, that.commitSha)
                && Objects.equals(databases, that.databases)
                && Objects.equals(issues, that.issues)
                && Objects.equals(links, that.links)
                && Objects.equals(migrations, that.migrations)
                && Objects.equals(parts, that.parts)
                && Objects.equals(resources, that.resources)
                && Objects.equals(volumes, that.volumes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                commitSha,
                databases,
                issues,
                links,
                migrations,
                parts,
                resources,
                volumes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArchitectureFacts{"
                + "commitSha="
                + commitSha
                + ", databases="
                + databases
                + ", issues="
                + issues
                + ", links="
                + links
                + ", migrations="
                + migrations
                + ", parts="
                + parts
                + ", resources="
                + resources
                + ", volumes="
                + volumes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArchitectureFacts}. */
    public static final class Builder {
        private String commitSha;
        private List<ArchDatabase> databases;
        private List<String> issues;
        private List<ArchLink> links;
        private List<MigrationFile> migrations;
        private List<ArchPart> parts;
        private List<ArchResource> resources;
        private List<ArchVolume> volumes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code commit_sha} property.
         *
         * @param commitSha the value
         * @return this builder
         */
        public Builder commitSha(String commitSha) {
            this.commitSha = commitSha;
            return this;
        }

        /**
         * The {@code databases} property.
         *
         * @param databases the value
         * @return this builder
         */
        public Builder databases(List<ArchDatabase> databases) {
            this.databases = Utils.mutableList(databases);
            return this;
        }

        /**
         * Adds an item to {@code databases}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDatabasesItem(ArchDatabase item) {
            if (this.databases == null) {
                this.databases = new ArrayList<>();
            }
            this.databases.add(item);
            return this;
        }

        /**
         * What could not be read: shown, never a reason to hide the rest.
         *
         * @param issues the value
         * @return this builder
         */
        public Builder issues(List<String> issues) {
            this.issues = Utils.mutableList(issues);
            return this;
        }

        /**
         * Adds an item to {@code issues}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addIssuesItem(String item) {
            if (this.issues == null) {
                this.issues = new ArrayList<>();
            }
            this.issues.add(item);
            return this;
        }

        /**
         * The {@code links} property.
         *
         * @param links the value
         * @return this builder
         */
        public Builder links(List<ArchLink> links) {
            this.links = Utils.mutableList(links);
            return this;
        }

        /**
         * Adds an item to {@code links}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinksItem(ArchLink item) {
            if (this.links == null) {
                this.links = new ArrayList<>();
            }
            this.links.add(item);
            return this;
        }

        /**
         * Every migration file, in the order the app applies them.
         *
         * @param migrations the value
         * @return this builder
         */
        public Builder migrations(List<MigrationFile> migrations) {
            this.migrations = Utils.mutableList(migrations);
            return this;
        }

        /**
         * Adds an item to {@code migrations}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMigrationsItem(MigrationFile item) {
            if (this.migrations == null) {
                this.migrations = new ArrayList<>();
            }
            this.migrations.add(item);
            return this;
        }

        /**
         * The {@code parts} property.
         *
         * @param parts the value
         * @return this builder
         */
        public Builder parts(List<ArchPart> parts) {
            this.parts = Utils.mutableList(parts);
            return this;
        }

        /**
         * Adds an item to {@code parts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPartsItem(ArchPart item) {
            if (this.parts == null) {
                this.parts = new ArrayList<>();
            }
            this.parts.add(item);
            return this;
        }

        /**
         * The {@code resources} property.
         *
         * @param resources the value
         * @return this builder
         */
        public Builder resources(List<ArchResource> resources) {
            this.resources = Utils.mutableList(resources);
            return this;
        }

        /**
         * Adds an item to {@code resources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResourcesItem(ArchResource item) {
            if (this.resources == null) {
                this.resources = new ArrayList<>();
            }
            this.resources.add(item);
            return this;
        }

        /**
         * The {@code volumes} property.
         *
         * @param volumes the value
         * @return this builder
         */
        public Builder volumes(List<ArchVolume> volumes) {
            this.volumes = Utils.mutableList(volumes);
            return this;
        }

        /**
         * Adds an item to {@code volumes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVolumesItem(ArchVolume item) {
            if (this.volumes == null) {
                this.volumes = new ArrayList<>();
            }
            this.volumes.add(item);
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code ArchitectureFacts}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArchitectureFacts build() {
            Utils.checkRequired(commitSha, "commit_sha");
            Utils.checkRequired(databases, "databases");
            Utils.checkRequired(issues, "issues");
            Utils.checkRequired(links, "links");
            Utils.checkRequired(migrations, "migrations");
            Utils.checkRequired(parts, "parts");
            Utils.checkRequired(resources, "resources");
            Utils.checkRequired(volumes, "volumes");
            return new ArchitectureFacts(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArchitectureFacts}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArchitectureFacts fromJson(String json) {
        return Utils.parse(json, ArchitectureFacts.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
