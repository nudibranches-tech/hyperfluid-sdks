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
 * One init container: runs to completion before the app's main container starts.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InitContainerInput {
    @JsonProperty("args")
    private List<String> args;

    @JsonProperty("command")
    private List<String> command;

    @JsonProperty("image_repository")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imageRepository = JsonField.missing();

    @JsonProperty("image_tag")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imageTag = JsonField.missing();

    @JsonProperty("inherit_env")
    private Boolean inheritEnv;

    @JsonProperty("mount_persistence")
    private Boolean mountPersistence;

    @JsonProperty("name")
    private String name;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InitContainerInput() {}

    private InitContainerInput(Builder builder) {
        this.args = Utils.copyList(builder.args);
        this.command = Utils.copyList(builder.command);
        this.imageRepository = builder.imageRepository;
        this.imageTag = builder.imageTag;
        this.inheritEnv = builder.inheritEnv;
        this.mountPersistence = builder.mountPersistence;
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InitContainerInput}.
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
        builder.imageRepository = imageRepository;
        builder.imageTag = imageTag;
        builder.inheritEnv = inheritEnv;
        builder.mountPersistence = mountPersistence;
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Arguments passed to the entrypoint.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> args() {
        return Optional.ofNullable(args);
    }

    /**
     * Entrypoint. Overrides the image ENTRYPOINT when non-empty.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> command() {
        return Optional.ofNullable(command);
    }

    /**
     * Image repository. Omit along with <code>image_tag</code> to run the app's own image, the
     * common case for a setup step that reuses the app's own binary/CLI.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imageRepository() {
        return imageRepository.asOptional();
    }

    /**
     * Image tag. Must be set together with <code>image_repository</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imageTag() {
        return imageTag.asOptional();
    }

    /**
     * Inherit the app's resolved environment (plain + secret-backed). Defaults to true.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> inheritEnv() {
        return Optional.ofNullable(inheritEnv);
    }

    /**
     * Mount the app's persistent volumes at their declared paths. Defaults to true.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> mountPersistence() {
        return Optional.ofNullable(mountPersistence);
    }

    /**
     * Name: DNS-1123 label, unique within the app, and distinct from the app's own container name.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
        InitContainerInput that = (InitContainerInput) o;
        return Objects.equals(args, that.args)
                && Objects.equals(command, that.command)
                && Objects.equals(imageRepository, that.imageRepository)
                && Objects.equals(imageTag, that.imageTag)
                && Objects.equals(inheritEnv, that.inheritEnv)
                && Objects.equals(mountPersistence, that.mountPersistence)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                args,
                command,
                imageRepository,
                imageTag,
                inheritEnv,
                mountPersistence,
                name,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "InitContainerInput{"
                + "args="
                + args
                + ", command="
                + command
                + ", imageRepository="
                + imageRepository
                + ", imageTag="
                + imageTag
                + ", inheritEnv="
                + inheritEnv
                + ", mountPersistence="
                + mountPersistence
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InitContainerInput}. */
    public static final class Builder {
        private List<String> args;
        private List<String> command;
        private JsonField<String> imageRepository = JsonField.missing();
        private JsonField<String> imageTag = JsonField.missing();
        private Boolean inheritEnv;
        private Boolean mountPersistence;
        private String name;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Arguments passed to the entrypoint.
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
         * Entrypoint. Overrides the image ENTRYPOINT when non-empty.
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
         * Image repository. Omit along with <code>image_tag</code> to run the app's own image, the
         * common case for a setup step that reuses the app's own binary/CLI.
         *
         * @param imageRepository the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageRepository(String imageRepository) {
            this.imageRepository = JsonField.ofNullable(imageRepository);
            return this;
        }

        /**
         * Image tag. Must be set together with <code>image_repository</code>.
         *
         * @param imageTag the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageTag(String imageTag) {
            this.imageTag = JsonField.ofNullable(imageTag);
            return this;
        }

        /**
         * Inherit the app's resolved environment (plain + secret-backed). Defaults to true.
         *
         * @param inheritEnv the value
         * @return this builder
         */
        public Builder inheritEnv(Boolean inheritEnv) {
            this.inheritEnv = inheritEnv;
            return this;
        }

        /**
         * Mount the app's persistent volumes at their declared paths. Defaults to true.
         *
         * @param mountPersistence the value
         * @return this builder
         */
        public Builder mountPersistence(Boolean mountPersistence) {
            this.mountPersistence = mountPersistence;
            return this;
        }

        /**
         * Name: DNS-1123 label, unique within the app, and distinct from the app's own container
         * name.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * The {@code InitContainerInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InitContainerInput build() {
            Utils.checkRequired(name, "name");
            return new InitContainerInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code InitContainerInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InitContainerInput fromJson(String json) {
        return Utils.parse(json, InitContainerInput.class);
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
