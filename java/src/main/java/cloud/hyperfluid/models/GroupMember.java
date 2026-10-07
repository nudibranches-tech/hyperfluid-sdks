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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * One member of a [<code>Group</code>]: a polymorphic principal (a user or a service account),
 * keyed the same way <code>grants</code> keys a principal. Carries the principal's human-readable
 * name so the management UI can list members without an N+1 lookup.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GroupMember {
    @JsonProperty("principal_id")
    private UUID principalId;

    @JsonProperty("principal_name")
    private String principalName;

    @JsonProperty("principal_type")
    private String principalType;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GroupMember() {}

    private GroupMember(Builder builder) {
        this.principalId = builder.principalId;
        this.principalName = builder.principalName;
        this.principalType = builder.principalType;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GroupMember}.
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
        builder.principalId = principalId;
        builder.principalName = principalName;
        builder.principalType = principalType;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code principal_id} property.
     *
     * @return the value, never null
     */
    public UUID principalId() {
        return Utils.required(principalId, "principal_id");
    }

    /**
     * A user's email or a service account's name (falls back to the id).
     *
     * @return the value, never null
     */
    public String principalName() {
        return Utils.required(principalName, "principal_name");
    }

    /**
     * <code>"user"</code> | <code>"service_account"</code>.
     *
     * @return the value, never null
     */
    public String principalType() {
        return Utils.required(principalType, "principal_type");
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
        GroupMember that = (GroupMember) o;
        return Objects.equals(principalId, that.principalId)
                && Objects.equals(principalName, that.principalName)
                && Objects.equals(principalType, that.principalType)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(principalId, principalName, principalType, additionalProperties);
    }

    @Override
    public String toString() {
        return "GroupMember{"
                + "principalId="
                + principalId
                + ", principalName="
                + principalName
                + ", principalType="
                + principalType
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GroupMember}. */
    public static final class Builder {
        private UUID principalId;
        private String principalName;
        private String principalType;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code principal_id} property.
         *
         * @param principalId the value
         * @return this builder
         */
        public Builder principalId(UUID principalId) {
            this.principalId = principalId;
            return this;
        }

        /**
         * A user's email or a service account's name (falls back to the id).
         *
         * @param principalName the value
         * @return this builder
         */
        public Builder principalName(String principalName) {
            this.principalName = principalName;
            return this;
        }

        /**
         * <code>"user"</code> | <code>"service_account"</code>.
         *
         * @param principalType the value
         * @return this builder
         */
        public Builder principalType(String principalType) {
            this.principalType = principalType;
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
         * The {@code GroupMember}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GroupMember build() {
            Utils.checkRequired(principalId, "principal_id");
            Utils.checkRequired(principalName, "principal_name");
            Utils.checkRequired(principalType, "principal_type");
            return new GroupMember(this);
        }
    }

    /**
     * Parse {@code json} as {@code GroupMember}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GroupMember fromJson(String json) {
        return Utils.parse(json, GroupMember.class);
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
