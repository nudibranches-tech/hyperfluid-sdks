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
 * Any member of the team but the version's writers (<code>excluded</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ResolvedApproverTeamVariant {
    @JsonProperty("excluded")
    private List<UUID> excluded;

    @JsonProperty("group_id")
    private UUID groupId;

    @JsonProperty("type")
    private String type = "team";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResolvedApproverTeamVariant() {}

    private ResolvedApproverTeamVariant(Builder builder) {
        this.excluded = Utils.copyList(builder.excluded);
        this.groupId = builder.groupId;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResolvedApproverTeamVariant}.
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
        builder.excluded = Utils.mutableList(excluded);
        builder.groupId = groupId;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code excluded} property.
     *
     * @return the value, never null
     */
    public List<UUID> excluded() {
        return Utils.required(excluded, "excluded");
    }

    /**
     * The {@code group_id} property.
     *
     * @return the value, never null
     */
    public UUID groupId() {
        return Utils.required(groupId, "group_id");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        ResolvedApproverTeamVariant that = (ResolvedApproverTeamVariant) o;
        return Objects.equals(excluded, that.excluded)
                && Objects.equals(groupId, that.groupId)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(excluded, groupId, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "ResolvedApproverTeamVariant{"
                + "excluded="
                + excluded
                + ", groupId="
                + groupId
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResolvedApproverTeamVariant}. */
    public static final class Builder {
        private List<UUID> excluded;
        private UUID groupId;
        private String type = "team";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code excluded} property.
         *
         * @param excluded the value
         * @return this builder
         */
        public Builder excluded(List<UUID> excluded) {
            this.excluded = Utils.mutableList(excluded);
            return this;
        }

        /**
         * Adds an item to {@code excluded}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExcludedItem(UUID item) {
            if (this.excluded == null) {
                this.excluded = new ArrayList<>();
            }
            this.excluded.add(item);
            return this;
        }

        /**
         * The {@code group_id} property.
         *
         * @param groupId the value
         * @return this builder
         */
        public Builder groupId(UUID groupId) {
            this.groupId = groupId;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code ResolvedApproverTeamVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResolvedApproverTeamVariant build() {
            Utils.checkRequired(excluded, "excluded");
            Utils.checkRequired(groupId, "group_id");
            Utils.checkRequired(type, "type");
            return new ResolvedApproverTeamVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResolvedApproverTeamVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResolvedApproverTeamVariant fromJson(String json) {
        return Utils.parse(json, ResolvedApproverTeamVariant.class);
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
