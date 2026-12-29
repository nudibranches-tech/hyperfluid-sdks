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
import java.util.UUID;

/**
 * A jar of the harbor's artifact store.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FlinkJarDto {
    @JsonProperty("args")
    private List<String> args;

    @JsonProperty("artifact_id")
    private UUID artifactId;

    @JsonProperty("entry_class")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> entryClass = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FlinkJarDto() {}

    private FlinkJarDto(Builder builder) {
        this.args = Utils.copyList(builder.args);
        this.artifactId = builder.artifactId;
        this.entryClass = builder.entryClass;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FlinkJarDto}.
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
        builder.artifactId = artifactId;
        builder.entryClass = entryClass;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code args} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> args() {
        return Optional.ofNullable(args);
    }

    /**
     * The {@code artifact_id} property.
     *
     * @return the value, never null
     */
    public UUID artifactId() {
        return Utils.required(artifactId, "artifact_id");
    }

    /**
     * The {@code entry_class} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> entryClass() {
        return entryClass.asOptional();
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
        FlinkJarDto that = (FlinkJarDto) o;
        return Objects.equals(args, that.args)
                && Objects.equals(artifactId, that.artifactId)
                && Objects.equals(entryClass, that.entryClass)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(args, artifactId, entryClass, additionalProperties);
    }

    @Override
    public String toString() {
        return "FlinkJarDto{"
                + "args="
                + args
                + ", artifactId="
                + artifactId
                + ", entryClass="
                + entryClass
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FlinkJarDto}. */
    public static final class Builder {
        private List<String> args;
        private UUID artifactId;
        private JsonField<String> entryClass = JsonField.missing();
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
         * The {@code artifact_id} property.
         *
         * @param artifactId the value
         * @return this builder
         */
        public Builder artifactId(UUID artifactId) {
            this.artifactId = artifactId;
            return this;
        }

        /**
         * The {@code entry_class} property.
         *
         * @param entryClass the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entryClass(String entryClass) {
            this.entryClass = JsonField.ofNullable(entryClass);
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
         * The {@code FlinkJarDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FlinkJarDto build() {
            Utils.checkRequired(artifactId, "artifact_id");
            return new FlinkJarDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code FlinkJarDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FlinkJarDto fromJson(String json) {
        return Utils.parse(json, FlinkJarDto.class);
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
