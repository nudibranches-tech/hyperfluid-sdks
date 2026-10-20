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
 * What a folder delete actually did. A partial delete is reported, never rounded up to success.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DeletePrefixResult {
    @JsonProperty("deleted")
    private Long deleted;

    @JsonProperty("failed")
    private List<ObjectDeleteFailure> failed;

    @JsonProperty("failed_count")
    private Long failedCount;

    @JsonProperty("prefix")
    private String prefix;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DeletePrefixResult() {}

    private DeletePrefixResult(Builder builder) {
        this.deleted = builder.deleted;
        this.failed = Utils.copyList(builder.failed);
        this.failedCount = builder.failedCount;
        this.prefix = builder.prefix;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DeletePrefixResult}.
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
        builder.deleted = deleted;
        builder.failed = Utils.mutableList(failed);
        builder.failedCount = failedCount;
        builder.prefix = prefix;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Objects removed under the prefix, nested folders included.
     *
     * @return the value, never null
     */
    public Long deleted() {
        return Utils.required(deleted, "deleted");
    }

    /**
     * Objects the store refused to delete (object lock, policy, …), at most the first 1000 of them.
     *
     * @return the value, never null
     */
    public List<ObjectDeleteFailure> failed() {
        return Utils.required(failed, "failed");
    }

    /**
     * How many objects the store refused in total, listed or not.
     *
     * @return the value, never null
     */
    public Long failedCount() {
        return Utils.required(failedCount, "failed_count");
    }

    /**
     * The {@code prefix} property.
     *
     * @return the value, never null
     */
    public String prefix() {
        return Utils.required(prefix, "prefix");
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
        DeletePrefixResult that = (DeletePrefixResult) o;
        return Objects.equals(deleted, that.deleted)
                && Objects.equals(failed, that.failed)
                && Objects.equals(failedCount, that.failedCount)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(deleted, failed, failedCount, prefix, additionalProperties);
    }

    @Override
    public String toString() {
        return "DeletePrefixResult{"
                + "deleted="
                + deleted
                + ", failed="
                + failed
                + ", failedCount="
                + failedCount
                + ", prefix="
                + prefix
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DeletePrefixResult}. */
    public static final class Builder {
        private Long deleted;
        private List<ObjectDeleteFailure> failed;
        private Long failedCount;
        private String prefix;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Objects removed under the prefix, nested folders included.
         *
         * @param deleted the value
         * @return this builder
         */
        public Builder deleted(Long deleted) {
            this.deleted = deleted;
            return this;
        }

        /**
         * Objects the store refused to delete (object lock, policy, …), at most the first 1000 of
         * them.
         *
         * @param failed the value
         * @return this builder
         */
        public Builder failed(List<ObjectDeleteFailure> failed) {
            this.failed = Utils.mutableList(failed);
            return this;
        }

        /**
         * Adds an item to {@code failed}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFailedItem(ObjectDeleteFailure item) {
            if (this.failed == null) {
                this.failed = new ArrayList<>();
            }
            this.failed.add(item);
            return this;
        }

        /**
         * How many objects the store refused in total, listed or not.
         *
         * @param failedCount the value
         * @return this builder
         */
        public Builder failedCount(Long failedCount) {
            this.failedCount = failedCount;
            return this;
        }

        /**
         * The {@code prefix} property.
         *
         * @param prefix the value
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = prefix;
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
         * The {@code DeletePrefixResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DeletePrefixResult build() {
            Utils.checkRequired(deleted, "deleted");
            Utils.checkRequired(failed, "failed");
            Utils.checkRequired(failedCount, "failed_count");
            Utils.checkRequired(prefix, "prefix");
            return new DeletePrefixResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code DeletePrefixResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DeletePrefixResult fromJson(String json) {
        return Utils.parse(json, DeletePrefixResult.class);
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
