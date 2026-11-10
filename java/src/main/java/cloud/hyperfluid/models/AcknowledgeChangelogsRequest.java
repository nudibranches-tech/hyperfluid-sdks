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
import java.util.UUID;

/**
 * Ids of the entries the caller has just read (the dialog's content).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AcknowledgeChangelogsRequest {
    @JsonProperty("entry_ids")
    private List<UUID> entryIds;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AcknowledgeChangelogsRequest() {}

    private AcknowledgeChangelogsRequest(Builder builder) {
        this.entryIds = Utils.copyList(builder.entryIds);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AcknowledgeChangelogsRequest}.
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
        builder.entryIds = Utils.mutableList(entryIds);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * 1 to 100 entry ids. Ids that are not published entries are ignored.
     *
     * @return the value, never null
     */
    public List<UUID> entryIds() {
        return Utils.required(entryIds, "entry_ids");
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
        AcknowledgeChangelogsRequest that = (AcknowledgeChangelogsRequest) o;
        return Objects.equals(entryIds, that.entryIds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(entryIds, additionalProperties);
    }

    @Override
    public String toString() {
        return "AcknowledgeChangelogsRequest{"
                + "entryIds="
                + entryIds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AcknowledgeChangelogsRequest}. */
    public static final class Builder {
        private List<UUID> entryIds;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * 1 to 100 entry ids. Ids that are not published entries are ignored.
         *
         * @param entryIds the value
         * @return this builder
         */
        public Builder entryIds(List<UUID> entryIds) {
            this.entryIds = Utils.mutableList(entryIds);
            return this;
        }

        /**
         * Adds an item to {@code entry_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntryIdsItem(UUID item) {
            if (this.entryIds == null) {
                this.entryIds = new ArrayList<>();
            }
            this.entryIds.add(item);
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
         * The {@code AcknowledgeChangelogsRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AcknowledgeChangelogsRequest build() {
            Utils.checkRequired(entryIds, "entry_ids");
            return new AcknowledgeChangelogsRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code AcknowledgeChangelogsRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AcknowledgeChangelogsRequest fromJson(String json) {
        return Utils.parse(json, AcknowledgeChangelogsRequest.class);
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
