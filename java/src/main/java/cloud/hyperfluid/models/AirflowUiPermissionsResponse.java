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
 * The last sync of IAM grants onto the environment's Keycloak roles. The operator re-runs it on
 * every reconcile (at least every 5 minutes), so a grant change reaches Airflow within that delay.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AirflowUiPermissionsResponse {
    @JsonProperty("applied_revision")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> appliedRevision = JsonField.missing();

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("synced_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> syncedAt = JsonField.missing();

    @JsonProperty("unresolved_principals")
    private Integer unresolvedPrincipals;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AirflowUiPermissionsResponse() {}

    private AirflowUiPermissionsResponse(Builder builder) {
        this.appliedRevision = builder.appliedRevision;
        this.error = builder.error;
        this.syncedAt = builder.syncedAt;
        this.unresolvedPrincipals = builder.unresolvedPrincipals;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AirflowUiPermissionsResponse}.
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
        builder.appliedRevision = appliedRevision;
        builder.error = error;
        builder.syncedAt = syncedAt;
        builder.unresolvedPrincipals = unresolvedPrincipals;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Revision of the grants now applied in Keycloak — equal to the <code>revision</code> of the
     * internal <code>ui-permissions</code> read at that time.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> appliedRevision() {
        return appliedRevision.asOptional();
    }

    /**
     * Why the last sync failed; absent when it succeeded.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * When the last successful sync ran (RFC 3339).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> syncedAt() {
        return syncedAt.asOptional();
    }

    /**
     * Principals granted in IAM with no account in the organization's realm yet (they have never
     * signed in); they get their access on a later sync.
     *
     * @return the value, never null
     */
    public Integer unresolvedPrincipals() {
        return Utils.required(unresolvedPrincipals, "unresolved_principals");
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
        AirflowUiPermissionsResponse that = (AirflowUiPermissionsResponse) o;
        return Objects.equals(appliedRevision, that.appliedRevision)
                && Objects.equals(error, that.error)
                && Objects.equals(syncedAt, that.syncedAt)
                && Objects.equals(unresolvedPrincipals, that.unresolvedPrincipals)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appliedRevision, error, syncedAt, unresolvedPrincipals, additionalProperties);
    }

    @Override
    public String toString() {
        return "AirflowUiPermissionsResponse{"
                + "appliedRevision="
                + appliedRevision
                + ", error="
                + error
                + ", syncedAt="
                + syncedAt
                + ", unresolvedPrincipals="
                + unresolvedPrincipals
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AirflowUiPermissionsResponse}. */
    public static final class Builder {
        private JsonField<String> appliedRevision = JsonField.missing();
        private JsonField<String> error = JsonField.missing();
        private JsonField<String> syncedAt = JsonField.missing();
        private Integer unresolvedPrincipals;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Revision of the grants now applied in Keycloak — equal to the <code>revision</code> of
         * the internal <code>ui-permissions</code> read at that time.
         *
         * @param appliedRevision the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder appliedRevision(String appliedRevision) {
            this.appliedRevision = JsonField.ofNullable(appliedRevision);
            return this;
        }

        /**
         * Why the last sync failed; absent when it succeeded.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * When the last successful sync ran (RFC 3339).
         *
         * @param syncedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder syncedAt(String syncedAt) {
            this.syncedAt = JsonField.ofNullable(syncedAt);
            return this;
        }

        /**
         * Principals granted in IAM with no account in the organization's realm yet (they have
         * never signed in); they get their access on a later sync.
         *
         * @param unresolvedPrincipals the value
         * @return this builder
         */
        public Builder unresolvedPrincipals(Integer unresolvedPrincipals) {
            this.unresolvedPrincipals = unresolvedPrincipals;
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
         * The {@code AirflowUiPermissionsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AirflowUiPermissionsResponse build() {
            Utils.checkRequired(unresolvedPrincipals, "unresolved_principals");
            return new AirflowUiPermissionsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AirflowUiPermissionsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AirflowUiPermissionsResponse fromJson(String json) {
        return Utils.parse(json, AirflowUiPermissionsResponse.class);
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
