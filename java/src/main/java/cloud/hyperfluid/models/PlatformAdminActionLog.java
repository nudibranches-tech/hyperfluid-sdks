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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Audit payload for a cockpit mutation. <code>actor</code> is the platform admin's validated token
 * subject (<code>sub</code>); the email, when the token carries one, is beside it in <code>
 * actor_email</code>. Rows written before <code>actor_email</code> existed hold the email (or the
 * subject) in <code>actor</code> and no <code>actor_email</code>, and so do the rows of the
 * internal CVE policy routes until #5896; <code>action</code> is a stable machine key (<code>
 * quota_profile_assigned</code>, <code>custom_limits_updated</code>, <code>feature_override_set
 * </code>, <code>feature_override_cleared</code>); <code>details</code> carries the action-specific
 * payload as string key/values (new plan slug, the limits written, the flag…) — stringly-typed so
 * the event enum keeps its <code>Eq</code> derive.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlatformAdminActionLog {
    @JsonProperty("action")
    private String action;

    @JsonProperty("actor")
    private String actor;

    @JsonProperty("actor_email")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> actorEmail = JsonField.missing();

    @JsonProperty("details")
    private Map<String, Object> details;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlatformAdminActionLog() {}

    private PlatformAdminActionLog(Builder builder) {
        this.action = builder.action;
        this.actor = builder.actor;
        this.actorEmail = builder.actorEmail;
        this.details = Utils.copyMap(builder.details);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlatformAdminActionLog}.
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
        builder.actor = actor;
        builder.actorEmail = actorEmail;
        builder.details = Utils.mutableMap(details);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
    }

    /**
     * The {@code actor} property.
     *
     * @return the value, never null
     */
    public String actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * The platform admin's email when the token carries one: informational, the IdP lets the user
     * change it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> actorEmail() {
        return actorEmail.asOptional();
    }

    /**
     * The {@code details} property.
     *
     * @return the value, never null
     */
    public Map<String, Object> details() {
        return Utils.required(details, "details");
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
        PlatformAdminActionLog that = (PlatformAdminActionLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(actor, that.actor)
                && Objects.equals(actorEmail, that.actorEmail)
                && Objects.equals(details, that.details)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(action, actor, actorEmail, details, additionalProperties);
    }

    @Override
    public String toString() {
        return "PlatformAdminActionLog{"
                + "action="
                + action
                + ", actor="
                + actor
                + ", actorEmail="
                + actorEmail
                + ", details="
                + details
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlatformAdminActionLog}. */
    public static final class Builder {
        private String action;
        private String actor;
        private JsonField<String> actorEmail = JsonField.missing();
        private Map<String, Object> details;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * The {@code actor} property.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(String actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The platform admin's email when the token carries one: informational, the IdP lets the
         * user change it.
         *
         * @param actorEmail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder actorEmail(String actorEmail) {
            this.actorEmail = JsonField.ofNullable(actorEmail);
            return this;
        }

        /**
         * The {@code details} property.
         *
         * @param details the value
         * @return this builder
         */
        public Builder details(Map<String, Object> details) {
            this.details = Utils.mutableMap(details);
            return this;
        }

        /**
         * Puts an entry in {@code details}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putDetailsItem(String key, Object item) {
            if (this.details == null) {
                this.details = new LinkedHashMap<>();
            }
            this.details.put(key, item);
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
         * The {@code PlatformAdminActionLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlatformAdminActionLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(details, "details");
            return new PlatformAdminActionLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlatformAdminActionLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PlatformAdminActionLog fromJson(String json) {
        return Utils.parse(json, PlatformAdminActionLog.class);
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
