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
import java.util.UUID;

/**
 * Audit payload for one step of Yggdrasil's process. <code>action</code> is a stable machine key (
 * <code>approved</code>, <code>approval_dismissed</code>, <code>apply_queued</code>, <code>applied
 * </code>, <code>apply_bounced</code>, <code>release_cut</code>, <code>signed_off</code>, <code>
 * pinned</code>, <code>returned</code>, <code>run_started</code>, <code>shipped</code>); <code>
 * actor_kind</code> is <code>human</code>, <code>ai</code> or <code>system</code>; <code>
 * on_behalf_of</code> names the person a job or the AI acted for. <code>details</code> carries the
 * step's own facts as strings (a layer, a hash, a release number, an environment, "no second
 * person" under Solo), never a credential or file content.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class YggdrasilProcessLog {
    @JsonProperty("action")
    private String action;

    @JsonProperty("actor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> actorId = JsonField.missing();

    @JsonProperty("actor_kind")
    private String actorKind;

    @JsonProperty("change_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> changeId = JsonField.missing();

    @JsonProperty("details")
    private Map<String, Object> details;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("on_behalf_of")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> onBehalfOf = JsonField.missing();

    @JsonProperty("product_id")
    private UUID productId;

    @JsonProperty("release_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> releaseId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private YggdrasilProcessLog() {}

    private YggdrasilProcessLog(Builder builder) {
        this.action = builder.action;
        this.actorId = builder.actorId;
        this.actorKind = builder.actorKind;
        this.changeId = builder.changeId;
        this.details = Utils.copyMap(builder.details);
        this.harborId = builder.harborId;
        this.onBehalfOf = builder.onBehalfOf;
        this.productId = builder.productId;
        this.releaseId = builder.releaseId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code YggdrasilProcessLog}.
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
        builder.actorId = actorId;
        builder.actorKind = actorKind;
        builder.changeId = changeId;
        builder.details = Utils.mutableMap(details);
        builder.harborId = harborId;
        builder.onBehalfOf = onBehalfOf;
        builder.productId = productId;
        builder.releaseId = releaseId;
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
     * The {@code actor_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> actorId() {
        return actorId.asOptional();
    }

    /**
     * The {@code actor_kind} property.
     *
     * @return the value, never null
     */
    public String actorKind() {
        return Utils.required(actorKind, "actor_kind");
    }

    /**
     * The {@code change_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> changeId() {
        return changeId.asOptional();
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
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code on_behalf_of} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> onBehalfOf() {
        return onBehalfOf.asOptional();
    }

    /**
     * The {@code product_id} property.
     *
     * @return the value, never null
     */
    public UUID productId() {
        return Utils.required(productId, "product_id");
    }

    /**
     * The {@code release_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> releaseId() {
        return releaseId.asOptional();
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
        YggdrasilProcessLog that = (YggdrasilProcessLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(actorId, that.actorId)
                && Objects.equals(actorKind, that.actorKind)
                && Objects.equals(changeId, that.changeId)
                && Objects.equals(details, that.details)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(onBehalfOf, that.onBehalfOf)
                && Objects.equals(productId, that.productId)
                && Objects.equals(releaseId, that.releaseId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                actorId,
                actorKind,
                changeId,
                details,
                harborId,
                onBehalfOf,
                productId,
                releaseId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "YggdrasilProcessLog{"
                + "action="
                + action
                + ", actorId="
                + actorId
                + ", actorKind="
                + actorKind
                + ", changeId="
                + changeId
                + ", details="
                + details
                + ", harborId="
                + harborId
                + ", onBehalfOf="
                + onBehalfOf
                + ", productId="
                + productId
                + ", releaseId="
                + releaseId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link YggdrasilProcessLog}. */
    public static final class Builder {
        private String action;
        private JsonField<UUID> actorId = JsonField.missing();
        private String actorKind;
        private JsonField<UUID> changeId = JsonField.missing();
        private Map<String, Object> details;
        private UUID harborId;
        private JsonField<UUID> onBehalfOf = JsonField.missing();
        private UUID productId;
        private JsonField<UUID> releaseId = JsonField.missing();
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
         * The {@code actor_id} property.
         *
         * @param actorId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder actorId(UUID actorId) {
            this.actorId = JsonField.ofNullable(actorId);
            return this;
        }

        /**
         * The {@code actor_kind} property.
         *
         * @param actorKind the value
         * @return this builder
         */
        public Builder actorKind(String actorKind) {
            this.actorKind = actorKind;
            return this;
        }

        /**
         * The {@code change_id} property.
         *
         * @param changeId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder changeId(UUID changeId) {
            this.changeId = JsonField.ofNullable(changeId);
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
         * The {@code on_behalf_of} property.
         *
         * @param onBehalfOf the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder onBehalfOf(UUID onBehalfOf) {
            this.onBehalfOf = JsonField.ofNullable(onBehalfOf);
            return this;
        }

        /**
         * The {@code product_id} property.
         *
         * @param productId the value
         * @return this builder
         */
        public Builder productId(UUID productId) {
            this.productId = productId;
            return this;
        }

        /**
         * The {@code release_id} property.
         *
         * @param releaseId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder releaseId(UUID releaseId) {
            this.releaseId = JsonField.ofNullable(releaseId);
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
         * The {@code YggdrasilProcessLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public YggdrasilProcessLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(actorKind, "actor_kind");
            Utils.checkRequired(details, "details");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(productId, "product_id");
            return new YggdrasilProcessLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code YggdrasilProcessLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static YggdrasilProcessLog fromJson(String json) {
        return Utils.parse(json, YggdrasilProcessLog.class);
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
