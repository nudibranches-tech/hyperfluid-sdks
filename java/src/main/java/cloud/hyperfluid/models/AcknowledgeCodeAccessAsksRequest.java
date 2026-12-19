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
 * The resume messages the session's agent has read the decisions of.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AcknowledgeCodeAccessAsksRequest {
    @JsonProperty("resume_ids")
    private List<UUID> resumeIds;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AcknowledgeCodeAccessAsksRequest() {}

    private AcknowledgeCodeAccessAsksRequest(Builder builder) {
        this.resumeIds = Utils.copyList(builder.resumeIds);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AcknowledgeCodeAccessAsksRequest}.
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
        builder.resumeIds = Utils.mutableList(resumeIds);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>resume_id</code>s of the asks whose decisions the agent read itself.
     *
     * @return the value, never null
     */
    public List<UUID> resumeIds() {
        return Utils.required(resumeIds, "resume_ids");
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
        AcknowledgeCodeAccessAsksRequest that = (AcknowledgeCodeAccessAsksRequest) o;
        return Objects.equals(resumeIds, that.resumeIds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resumeIds, additionalProperties);
    }

    @Override
    public String toString() {
        return "AcknowledgeCodeAccessAsksRequest{"
                + "resumeIds="
                + resumeIds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AcknowledgeCodeAccessAsksRequest}. */
    public static final class Builder {
        private List<UUID> resumeIds;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>resume_id</code>s of the asks whose decisions the agent read itself.
         *
         * @param resumeIds the value
         * @return this builder
         */
        public Builder resumeIds(List<UUID> resumeIds) {
            this.resumeIds = Utils.mutableList(resumeIds);
            return this;
        }

        /**
         * Adds an item to {@code resume_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResumeIdsItem(UUID item) {
            if (this.resumeIds == null) {
                this.resumeIds = new ArrayList<>();
            }
            this.resumeIds.add(item);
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
         * The {@code AcknowledgeCodeAccessAsksRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AcknowledgeCodeAccessAsksRequest build() {
            Utils.checkRequired(resumeIds, "resume_ids");
            return new AcknowledgeCodeAccessAsksRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code AcknowledgeCodeAccessAsksRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AcknowledgeCodeAccessAsksRequest fromJson(String json) {
        return Utils.parse(json, AcknowledgeCodeAccessAsksRequest.class);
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
