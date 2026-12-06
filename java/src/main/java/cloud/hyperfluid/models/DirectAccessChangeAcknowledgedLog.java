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
 * A member acknowledged a change of access made outside a request (ADR-0077 cycle 2, B15). The note
 * the member wrote is untrusted text and stays in the change's record, never here.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DirectAccessChangeAcknowledgedLog {
    @JsonProperty("acknowledged_by")
    private UUID acknowledgedBy;

    @JsonProperty("actor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> actor = JsonField.missing();

    @JsonProperty("change")
    private String change;

    @JsonProperty("change_id")
    private UUID changeId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DirectAccessChangeAcknowledgedLog() {}

    private DirectAccessChangeAcknowledgedLog(Builder builder) {
        this.acknowledgedBy = builder.acknowledgedBy;
        this.actor = builder.actor;
        this.change = builder.change;
        this.changeId = builder.changeId;
        this.organizationId = builder.organizationId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DirectAccessChangeAcknowledgedLog}.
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
        builder.acknowledgedBy = acknowledgedBy;
        builder.actor = actor;
        builder.change = change;
        builder.changeId = changeId;
        builder.organizationId = organizationId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>users.id</code> of the member who acknowledged.
     *
     * @return the value, never null
     */
    public UUID acknowledgedBy() {
        return Utils.required(acknowledgedBy, "acknowledged_by");
    }

    /**
     * <code>user:&lt;id&gt;</code> or <code>service_account:&lt;id&gt;</code> of whoever made the
     * change; absent for a change of the platform.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> actor() {
        return actor.asOptional();
    }

    /**
     * What changed, as <code>direct_access_changed</code> names it.
     *
     * @return the value, never null
     */
    public String change() {
        return Utils.required(change, "change");
    }

    /**
     * The <code>direct_access_events</code> row that was acknowledged; the same id the <code>
     * direct_access_changed</code> event of that change carries.
     *
     * @return the value, never null
     */
    public UUID changeId() {
        return Utils.required(changeId, "change_id");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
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
        DirectAccessChangeAcknowledgedLog that = (DirectAccessChangeAcknowledgedLog) o;
        return Objects.equals(acknowledgedBy, that.acknowledgedBy)
                && Objects.equals(actor, that.actor)
                && Objects.equals(change, that.change)
                && Objects.equals(changeId, that.changeId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                acknowledgedBy, actor, change, changeId, organizationId, additionalProperties);
    }

    @Override
    public String toString() {
        return "DirectAccessChangeAcknowledgedLog{"
                + "acknowledgedBy="
                + acknowledgedBy
                + ", actor="
                + actor
                + ", change="
                + change
                + ", changeId="
                + changeId
                + ", organizationId="
                + organizationId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DirectAccessChangeAcknowledgedLog}. */
    public static final class Builder {
        private UUID acknowledgedBy;
        private JsonField<String> actor = JsonField.missing();
        private String change;
        private UUID changeId;
        private UUID organizationId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>users.id</code> of the member who acknowledged.
         *
         * @param acknowledgedBy the value
         * @return this builder
         */
        public Builder acknowledgedBy(UUID acknowledgedBy) {
            this.acknowledgedBy = acknowledgedBy;
            return this;
        }

        /**
         * <code>user:&lt;id&gt;</code> or <code>service_account:&lt;id&gt;</code> of whoever made
         * the change; absent for a change of the platform.
         *
         * @param actor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder actor(String actor) {
            this.actor = JsonField.ofNullable(actor);
            return this;
        }

        /**
         * What changed, as <code>direct_access_changed</code> names it.
         *
         * @param change the value
         * @return this builder
         */
        public Builder change(String change) {
            this.change = change;
            return this;
        }

        /**
         * The <code>direct_access_events</code> row that was acknowledged; the same id the <code>
         * direct_access_changed</code> event of that change carries.
         *
         * @param changeId the value
         * @return this builder
         */
        public Builder changeId(UUID changeId) {
            this.changeId = changeId;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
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
         * The {@code DirectAccessChangeAcknowledgedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DirectAccessChangeAcknowledgedLog build() {
            Utils.checkRequired(acknowledgedBy, "acknowledged_by");
            Utils.checkRequired(change, "change");
            Utils.checkRequired(changeId, "change_id");
            Utils.checkRequired(organizationId, "organization_id");
            return new DirectAccessChangeAcknowledgedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code DirectAccessChangeAcknowledgedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DirectAccessChangeAcknowledgedLog fromJson(String json) {
        return Utils.parse(json, DirectAccessChangeAcknowledgedLog.class);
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
