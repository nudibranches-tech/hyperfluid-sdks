// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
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
import java.util.Optional;

/**
 * What a release runs, copied into the release when it is built.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Runtime {
    @JsonProperty("args")
    private List<String> args;

    @JsonProperty("command")
    private List<String> command;

    @JsonProperty("health_path")
    private String healthPath;

    @JsonProperty("image_digest")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imageDigest = JsonField.missing();

    @JsonProperty("image_repository")
    private String imageRepository;

    @JsonProperty("image_tag")
    private String imageTag;

    @JsonProperty("persistence")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Persistence> persistence = JsonField.missing();

    @JsonProperty("port")
    private Integer port;

    @JsonProperty("schedule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> schedule = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Runtime() {}

    private Runtime(Builder builder) {
        this.args = Utils.copyList(builder.args);
        this.command = Utils.copyList(builder.command);
        this.healthPath = builder.healthPath;
        this.imageDigest = builder.imageDigest;
        this.imageRepository = builder.imageRepository;
        this.imageTag = builder.imageTag;
        this.persistence = builder.persistence;
        this.port = builder.port;
        this.schedule = builder.schedule;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Runtime}.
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
        builder.args = Utils.mutableList(args);
        builder.command = Utils.mutableList(command);
        builder.healthPath = healthPath;
        builder.imageDigest = imageDigest;
        builder.imageRepository = imageRepository;
        builder.imageTag = imageTag;
        builder.persistence = persistence;
        builder.port = port;
        builder.schedule = schedule;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code args} property.
     *
     * @return the value, never null
     */
    public List<String> args() {
        return Utils.required(args, "args");
    }

    /**
     * The {@code command} property.
     *
     * @return the value, never null
     */
    public List<String> command() {
        return Utils.required(command, "command");
    }

    /**
     * The health check path; empty for a <code>job</code> part.
     *
     * @return the value, never null
     */
    public String healthPath() {
        return Utils.required(healthPath, "health_path");
    }

    /**
     * The manifest digest the image is pinned by (<code>sha256:…</code>), read from the registry by
     * the Build: the app runs <code>repository:tag&#64;digest</code>, so a moved tag never changes
     * what runs.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imageDigest() {
        return imageDigest.asOptional();
    }

    /**
     * The {@code image_repository} property.
     *
     * @return the value, never null
     */
    public String imageRepository() {
        return Utils.required(imageRepository, "image_repository");
    }

    /**
     * The {@code image_tag} property.
     *
     * @return the value, never null
     */
    public String imageTag() {
        return Utils.required(imageTag, "image_tag");
    }

    /**
     * The {@code persistence} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Persistence> persistence() {
        return persistence.asOptional();
    }

    /**
     * The port the part listens on; 0 for a <code>job</code> part, which listens on none.
     *
     * @return the value, never null
     */
    public Integer port() {
        return Utils.required(port, "port");
    }

    /**
     * When a <code>job</code> part runs (its cron schedule): the app is a CronJob. Absent for a
     * part that serves, so the runtime of a <code>web</code>/<code>service</code> part (and every
     * release hash before job parts) stays byte-identical.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> schedule() {
        return schedule.asOptional();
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
        Runtime that = (Runtime) o;
        return Objects.equals(args, that.args)
                && Objects.equals(command, that.command)
                && Objects.equals(healthPath, that.healthPath)
                && Objects.equals(imageDigest, that.imageDigest)
                && Objects.equals(imageRepository, that.imageRepository)
                && Objects.equals(imageTag, that.imageTag)
                && Objects.equals(persistence, that.persistence)
                && Objects.equals(port, that.port)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                args,
                command,
                healthPath,
                imageDigest,
                imageRepository,
                imageTag,
                persistence,
                port,
                schedule,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Runtime{"
                + "args="
                + args
                + ", command="
                + command
                + ", healthPath="
                + healthPath
                + ", imageDigest="
                + imageDigest
                + ", imageRepository="
                + imageRepository
                + ", imageTag="
                + imageTag
                + ", persistence="
                + persistence
                + ", port="
                + port
                + ", schedule="
                + schedule
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Runtime}. */
    public static final class Builder {
        private List<String> args;
        private List<String> command;
        private String healthPath;
        private JsonField<String> imageDigest = JsonField.missing();
        private String imageRepository;
        private String imageTag;
        private JsonField<Persistence> persistence = JsonField.missing();
        private Integer port;
        private JsonField<String> schedule = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code args} property.
         *
         * @param args the value
         * @return this builder
         */
        public Builder args(List<String> args) {
            this.args = Utils.mutableList(args);
            return this;
        }

        /**
         * Adds an item to {@code args}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addArgsItem(String item) {
            if (this.args == null) {
                this.args = new ArrayList<>();
            }
            this.args.add(item);
            return this;
        }

        /**
         * The {@code command} property.
         *
         * @param command the value
         * @return this builder
         */
        public Builder command(List<String> command) {
            this.command = Utils.mutableList(command);
            return this;
        }

        /**
         * Adds an item to {@code command}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCommandItem(String item) {
            if (this.command == null) {
                this.command = new ArrayList<>();
            }
            this.command.add(item);
            return this;
        }

        /**
         * The health check path; empty for a <code>job</code> part.
         *
         * @param healthPath the value
         * @return this builder
         */
        public Builder healthPath(String healthPath) {
            this.healthPath = healthPath;
            return this;
        }

        /**
         * The manifest digest the image is pinned by (<code>sha256:…</code>), read from the
         * registry by the Build: the app runs <code>repository:tag&#64;digest</code>, so a moved
         * tag never changes what runs.
         *
         * @param imageDigest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageDigest(String imageDigest) {
            this.imageDigest = JsonField.ofNullable(imageDigest);
            return this;
        }

        /**
         * The {@code image_repository} property.
         *
         * @param imageRepository the value
         * @return this builder
         */
        public Builder imageRepository(String imageRepository) {
            this.imageRepository = imageRepository;
            return this;
        }

        /**
         * The {@code image_tag} property.
         *
         * @param imageTag the value
         * @return this builder
         */
        public Builder imageTag(String imageTag) {
            this.imageTag = imageTag;
            return this;
        }

        /**
         * The {@code persistence} property.
         *
         * @param persistence the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder persistence(Persistence persistence) {
            this.persistence = JsonField.ofNullable(persistence);
            return this;
        }

        /**
         * The port the part listens on; 0 for a <code>job</code> part, which listens on none.
         *
         * @param port the value
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = port;
            return this;
        }

        /**
         * When a <code>job</code> part runs (its cron schedule): the app is a CronJob. Absent for a
         * part that serves, so the runtime of a <code>web</code>/<code>service</code> part (and
         * every release hash before job parts) stays byte-identical.
         *
         * @param schedule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder schedule(String schedule) {
            this.schedule = JsonField.ofNullable(schedule);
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
         * The {@code Runtime}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Runtime build() {
            Utils.checkRequired(args, "args");
            Utils.checkRequired(command, "command");
            Utils.checkRequired(healthPath, "health_path");
            Utils.checkRequired(imageRepository, "image_repository");
            Utils.checkRequired(imageTag, "image_tag");
            Utils.checkRequired(port, "port");
            return new Runtime(this);
        }
    }

    /**
     * Parse {@code json} as {@code Runtime}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Runtime fromJson(String json) {
        return Utils.parse(json, Runtime.class);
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
