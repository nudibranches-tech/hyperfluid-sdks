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
 * Which objects a rule applies to. Absent, or with nothing set, the whole bucket.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LifecycleFilterInput {
    @JsonProperty("object_size_greater_than")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> objectSizeGreaterThan = JsonField.missing();

    @JsonProperty("object_size_less_than")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> objectSizeLessThan = JsonField.missing();

    @JsonProperty("prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> prefix = JsonField.missing();

    @JsonProperty("tags")
    private List<BucketTagInput> tags;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LifecycleFilterInput() {}

    private LifecycleFilterInput(Builder builder) {
        this.objectSizeGreaterThan = builder.objectSizeGreaterThan;
        this.objectSizeLessThan = builder.objectSizeLessThan;
        this.prefix = builder.prefix;
        this.tags = Utils.copyList(builder.tags);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LifecycleFilterInput}.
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
        builder.objectSizeGreaterThan = objectSizeGreaterThan;
        builder.objectSizeLessThan = objectSizeLessThan;
        builder.prefix = prefix;
        builder.tags = Utils.mutableList(tags);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code object_size_greater_than} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> objectSizeGreaterThan() {
        return objectSizeGreaterThan.asOptional();
    }

    /**
     * The {@code object_size_less_than} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> objectSizeLessThan() {
        return objectSizeLessThan.asOptional();
    }

    /**
     * The {@code prefix} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> prefix() {
        return prefix.asOptional();
    }

    /**
     * The {@code tags} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<BucketTagInput>> tags() {
        return Optional.ofNullable(tags);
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
        LifecycleFilterInput that = (LifecycleFilterInput) o;
        return Objects.equals(objectSizeGreaterThan, that.objectSizeGreaterThan)
                && Objects.equals(objectSizeLessThan, that.objectSizeLessThan)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(tags, that.tags)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                objectSizeGreaterThan, objectSizeLessThan, prefix, tags, additionalProperties);
    }

    @Override
    public String toString() {
        return "LifecycleFilterInput{"
                + "objectSizeGreaterThan="
                + objectSizeGreaterThan
                + ", objectSizeLessThan="
                + objectSizeLessThan
                + ", prefix="
                + prefix
                + ", tags="
                + tags
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LifecycleFilterInput}. */
    public static final class Builder {
        private JsonField<Long> objectSizeGreaterThan = JsonField.missing();
        private JsonField<Long> objectSizeLessThan = JsonField.missing();
        private JsonField<String> prefix = JsonField.missing();
        private List<BucketTagInput> tags;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code object_size_greater_than} property.
         *
         * @param objectSizeGreaterThan the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder objectSizeGreaterThan(Long objectSizeGreaterThan) {
            this.objectSizeGreaterThan = JsonField.ofNullable(objectSizeGreaterThan);
            return this;
        }

        /**
         * The {@code object_size_less_than} property.
         *
         * @param objectSizeLessThan the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder objectSizeLessThan(Long objectSizeLessThan) {
            this.objectSizeLessThan = JsonField.ofNullable(objectSizeLessThan);
            return this;
        }

        /**
         * The {@code prefix} property.
         *
         * @param prefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = JsonField.ofNullable(prefix);
            return this;
        }

        /**
         * The {@code tags} property.
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(List<BucketTagInput> tags) {
            this.tags = Utils.mutableList(tags);
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(BucketTagInput item) {
            if (this.tags == null) {
                this.tags = new ArrayList<>();
            }
            this.tags.add(item);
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
         * The {@code LifecycleFilterInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LifecycleFilterInput build() {
            return new LifecycleFilterInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code LifecycleFilterInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LifecycleFilterInput fromJson(String json) {
        return Utils.parse(json, LifecycleFilterInput.class);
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
