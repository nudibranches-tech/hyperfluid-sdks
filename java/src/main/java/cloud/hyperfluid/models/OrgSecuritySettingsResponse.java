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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Response for organization security settings.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OrgSecuritySettingsResponse {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("office_hours_enabled")
    private Boolean officeHoursEnabled;

    @JsonProperty("office_hours_end_utc")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> officeHoursEndUtc = JsonField.missing();

    @JsonProperty("office_hours_start_utc")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> officeHoursStartUtc = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("zero_trust_mode")
    private Boolean zeroTrustMode;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrgSecuritySettingsResponse() {}

    private OrgSecuritySettingsResponse(Builder builder) {
        this.createdAt = builder.createdAt;
        this.officeHoursEnabled = builder.officeHoursEnabled;
        this.officeHoursEndUtc = builder.officeHoursEndUtc;
        this.officeHoursStartUtc = builder.officeHoursStartUtc;
        this.organizationId = builder.organizationId;
        this.updatedAt = builder.updatedAt;
        this.zeroTrustMode = builder.zeroTrustMode;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrgSecuritySettingsResponse}.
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
        builder.createdAt = createdAt;
        builder.officeHoursEnabled = officeHoursEnabled;
        builder.officeHoursEndUtc = officeHoursEndUtc;
        builder.officeHoursStartUtc = officeHoursStartUtc;
        builder.organizationId = organizationId;
        builder.updatedAt = updatedAt;
        builder.zeroTrustMode = zeroTrustMode;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code office_hours_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean officeHoursEnabled() {
        return Utils.required(officeHoursEnabled, "office_hours_enabled");
    }

    /**
     * The {@code office_hours_end_utc} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> officeHoursEndUtc() {
        return officeHoursEndUtc.asOptional();
    }

    /**
     * The {@code office_hours_start_utc} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> officeHoursStartUtc() {
        return officeHoursStartUtc.asOptional();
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
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
    }

    /**
     * The {@code zero_trust_mode} property.
     *
     * @return the value, never null
     */
    public Boolean zeroTrustMode() {
        return Utils.required(zeroTrustMode, "zero_trust_mode");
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
        OrgSecuritySettingsResponse that = (OrgSecuritySettingsResponse) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(officeHoursEnabled, that.officeHoursEnabled)
                && Objects.equals(officeHoursEndUtc, that.officeHoursEndUtc)
                && Objects.equals(officeHoursStartUtc, that.officeHoursStartUtc)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(zeroTrustMode, that.zeroTrustMode)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                officeHoursEnabled,
                officeHoursEndUtc,
                officeHoursStartUtc,
                organizationId,
                updatedAt,
                zeroTrustMode,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OrgSecuritySettingsResponse{"
                + "createdAt="
                + createdAt
                + ", officeHoursEnabled="
                + officeHoursEnabled
                + ", officeHoursEndUtc="
                + officeHoursEndUtc
                + ", officeHoursStartUtc="
                + officeHoursStartUtc
                + ", organizationId="
                + organizationId
                + ", updatedAt="
                + updatedAt
                + ", zeroTrustMode="
                + zeroTrustMode
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrgSecuritySettingsResponse}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private Boolean officeHoursEnabled;
        private JsonField<String> officeHoursEndUtc = JsonField.missing();
        private JsonField<String> officeHoursStartUtc = JsonField.missing();
        private UUID organizationId;
        private OffsetDateTime updatedAt;
        private Boolean zeroTrustMode;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code office_hours_enabled} property.
         *
         * @param officeHoursEnabled the value
         * @return this builder
         */
        public Builder officeHoursEnabled(Boolean officeHoursEnabled) {
            this.officeHoursEnabled = officeHoursEnabled;
            return this;
        }

        /**
         * The {@code office_hours_end_utc} property.
         *
         * @param officeHoursEndUtc the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder officeHoursEndUtc(String officeHoursEndUtc) {
            this.officeHoursEndUtc = JsonField.ofNullable(officeHoursEndUtc);
            return this;
        }

        /**
         * The {@code office_hours_start_utc} property.
         *
         * @param officeHoursStartUtc the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder officeHoursStartUtc(String officeHoursStartUtc) {
            this.officeHoursStartUtc = JsonField.ofNullable(officeHoursStartUtc);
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
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * The {@code zero_trust_mode} property.
         *
         * @param zeroTrustMode the value
         * @return this builder
         */
        public Builder zeroTrustMode(Boolean zeroTrustMode) {
            this.zeroTrustMode = zeroTrustMode;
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
         * The {@code OrgSecuritySettingsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrgSecuritySettingsResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(officeHoursEnabled, "office_hours_enabled");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(zeroTrustMode, "zero_trust_mode");
            return new OrgSecuritySettingsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrgSecuritySettingsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrgSecuritySettingsResponse fromJson(String json) {
        return Utils.parse(json, OrgSecuritySettingsResponse.class);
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
