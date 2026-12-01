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
 * Audit payload for a write on a Code session by someone other than its owner (ADR-0074).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeSessionActionLog {
    @JsonProperty("action")
    private String action;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("owner_user_id")
    private String ownerUserId;

    @JsonProperty("session_id")
    private UUID sessionId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeSessionActionLog() {}

    private CodeSessionActionLog(Builder builder) {
        this.action = builder.action;
        this.harborId = builder.harborId;
        this.ownerUserId = builder.ownerUserId;
        this.sessionId = builder.sessionId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeSessionActionLog}.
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
        builder.action = action;
        builder.harborId = harborId;
        builder.ownerUserId = ownerUserId;
        builder.sessionId = sessionId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>delete</code>, <code>fork</code>.
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The session owner's identity-provider id.
     *
     * @return the value, never null
     */
    public String ownerUserId() {
        return Utils.required(ownerUserId, "owner_user_id");
    }

    /**
     * The {@code session_id} property.
     *
     * @return the value, never null
     */
    public UUID sessionId() {
        return Utils.required(sessionId, "session_id");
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
        CodeSessionActionLog that = (CodeSessionActionLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(ownerUserId, that.ownerUserId)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(action, harborId, ownerUserId, sessionId, additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeSessionActionLog{"
                + "action="
                + action
                + ", harborId="
                + harborId
                + ", ownerUserId="
                + ownerUserId
                + ", sessionId="
                + sessionId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeSessionActionLog}. */
    public static final class Builder {
        private String action;
        private UUID harborId;
        private String ownerUserId;
        private UUID sessionId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>delete</code>, <code>fork</code>.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The session owner's identity-provider id.
         *
         * @param ownerUserId the value
         * @return this builder
         */
        public Builder ownerUserId(String ownerUserId) {
            this.ownerUserId = ownerUserId;
            return this;
        }

        /**
         * The {@code session_id} property.
         *
         * @param sessionId the value
         * @return this builder
         */
        public Builder sessionId(UUID sessionId) {
            this.sessionId = sessionId;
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
         * The {@code CodeSessionActionLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeSessionActionLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(ownerUserId, "owner_user_id");
            Utils.checkRequired(sessionId, "session_id");
            return new CodeSessionActionLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeSessionActionLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeSessionActionLog fromJson(String json) {
        return Utils.parse(json, CodeSessionActionLog.class);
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
