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
 * Request to update organization security settings.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateOrgSecuritySettingsBody {
    @JsonProperty("office_hours_enabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> officeHoursEnabled = JsonField.missing();

    @JsonProperty("office_hours_end_utc")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> officeHoursEndUtc = JsonField.missing();

    @JsonProperty("office_hours_start_utc")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> officeHoursStartUtc = JsonField.missing();

    @JsonProperty("zero_trust_mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> zeroTrustMode = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateOrgSecuritySettingsBody() {}

    private UpdateOrgSecuritySettingsBody(Builder builder) {
        this.officeHoursEnabled = builder.officeHoursEnabled;
        this.officeHoursEndUtc = builder.officeHoursEndUtc;
        this.officeHoursStartUtc = builder.officeHoursStartUtc;
        this.zeroTrustMode = builder.zeroTrustMode;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateOrgSecuritySettingsBody}.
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
        builder.officeHoursEnabled = officeHoursEnabled;
        builder.officeHoursEndUtc = officeHoursEndUtc;
        builder.officeHoursStartUtc = officeHoursStartUtc;
        builder.zeroTrustMode = zeroTrustMode;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code office_hours_enabled} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> officeHoursEnabled() {
        return officeHoursEnabled.asOptional();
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
     * The {@code zero_trust_mode} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> zeroTrustMode() {
        return zeroTrustMode.asOptional();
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
        UpdateOrgSecuritySettingsBody that = (UpdateOrgSecuritySettingsBody) o;
        return Objects.equals(officeHoursEnabled, that.officeHoursEnabled)
                && Objects.equals(officeHoursEndUtc, that.officeHoursEndUtc)
                && Objects.equals(officeHoursStartUtc, that.officeHoursStartUtc)
                && Objects.equals(zeroTrustMode, that.zeroTrustMode)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                officeHoursEnabled,
                officeHoursEndUtc,
                officeHoursStartUtc,
                zeroTrustMode,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateOrgSecuritySettingsBody{"
                + "officeHoursEnabled="
                + officeHoursEnabled
                + ", officeHoursEndUtc="
                + officeHoursEndUtc
                + ", officeHoursStartUtc="
                + officeHoursStartUtc
                + ", zeroTrustMode="
                + zeroTrustMode
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateOrgSecuritySettingsBody}. */
    public static final class Builder {
        private JsonField<Boolean> officeHoursEnabled = JsonField.missing();
        private JsonField<String> officeHoursEndUtc = JsonField.missing();
        private JsonField<String> officeHoursStartUtc = JsonField.missing();
        private JsonField<Boolean> zeroTrustMode = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code office_hours_enabled} property.
         *
         * @param officeHoursEnabled the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder officeHoursEnabled(Boolean officeHoursEnabled) {
            this.officeHoursEnabled = JsonField.ofNullable(officeHoursEnabled);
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
         * The {@code zero_trust_mode} property.
         *
         * @param zeroTrustMode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder zeroTrustMode(Boolean zeroTrustMode) {
            this.zeroTrustMode = JsonField.ofNullable(zeroTrustMode);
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
         * The {@code UpdateOrgSecuritySettingsBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateOrgSecuritySettingsBody build() {
            return new UpdateOrgSecuritySettingsBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateOrgSecuritySettingsBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateOrgSecuritySettingsBody fromJson(String json) {
        return Utils.parse(json, UpdateOrgSecuritySettingsBody.class);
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
