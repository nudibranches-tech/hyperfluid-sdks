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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InvitationPreview {
    @JsonProperty("access_summary")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InvitationAccessSummary> accessSummary = JsonField.missing();

    @JsonProperty("email")
    private String email;

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("inviter_name")
    private String inviterName;

    @JsonProperty("is_accepted")
    private Boolean isAccepted;

    @JsonProperty("is_declined")
    private Boolean isDeclined;

    @JsonProperty("is_expired")
    private Boolean isExpired;

    @JsonProperty("organization_name")
    private String organizationName;

    @JsonProperty("organization_slug")
    private String organizationSlug;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InvitationPreview() {}

    private InvitationPreview(Builder builder) {
        this.accessSummary = builder.accessSummary;
        this.email = builder.email;
        this.expiresAt = builder.expiresAt;
        this.inviterName = builder.inviterName;
        this.isAccepted = builder.isAccepted;
        this.isDeclined = builder.isDeclined;
        this.isExpired = builder.isExpired;
        this.organizationName = builder.organizationName;
        this.organizationSlug = builder.organizationSlug;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InvitationPreview}.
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
        builder.accessSummary = accessSummary;
        builder.email = email;
        builder.expiresAt = expiresAt;
        builder.inviterName = inviterName;
        builder.isAccepted = isAccepted;
        builder.isDeclined = isDeclined;
        builder.isExpired = isExpired;
        builder.organizationName = organizationName;
        builder.organizationSlug = organizationSlug;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access_summary} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<InvitationAccessSummary> accessSummary() {
        return accessSummary.asOptional();
    }

    /**
     * The {@code email} property.
     *
     * @return the value, never null
     */
    public String email() {
        return Utils.required(email, "email");
    }

    /**
     * The {@code expires_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime expiresAt() {
        return Utils.required(expiresAt, "expires_at");
    }

    /**
     * The {@code inviter_name} property.
     *
     * @return the value, never null
     */
    public String inviterName() {
        return Utils.required(inviterName, "inviter_name");
    }

    /**
     * The {@code is_accepted} property.
     *
     * @return the value, never null
     */
    public Boolean isAccepted() {
        return Utils.required(isAccepted, "is_accepted");
    }

    /**
     * The {@code is_declined} property.
     *
     * @return the value, never null
     */
    public Boolean isDeclined() {
        return Utils.required(isDeclined, "is_declined");
    }

    /**
     * The {@code is_expired} property.
     *
     * @return the value, never null
     */
    public Boolean isExpired() {
        return Utils.required(isExpired, "is_expired");
    }

    /**
     * The {@code organization_name} property.
     *
     * @return the value, never null
     */
    public String organizationName() {
        return Utils.required(organizationName, "organization_name");
    }

    /**
     * The {@code organization_slug} property.
     *
     * @return the value, never null
     */
    public String organizationSlug() {
        return Utils.required(organizationSlug, "organization_slug");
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
        InvitationPreview that = (InvitationPreview) o;
        return Objects.equals(accessSummary, that.accessSummary)
                && Objects.equals(email, that.email)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(inviterName, that.inviterName)
                && Objects.equals(isAccepted, that.isAccepted)
                && Objects.equals(isDeclined, that.isDeclined)
                && Objects.equals(isExpired, that.isExpired)
                && Objects.equals(organizationName, that.organizationName)
                && Objects.equals(organizationSlug, that.organizationSlug)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accessSummary,
                email,
                expiresAt,
                inviterName,
                isAccepted,
                isDeclined,
                isExpired,
                organizationName,
                organizationSlug,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "InvitationPreview{"
                + "accessSummary="
                + accessSummary
                + ", email="
                + email
                + ", expiresAt="
                + expiresAt
                + ", inviterName="
                + inviterName
                + ", isAccepted="
                + isAccepted
                + ", isDeclined="
                + isDeclined
                + ", isExpired="
                + isExpired
                + ", organizationName="
                + organizationName
                + ", organizationSlug="
                + organizationSlug
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InvitationPreview}. */
    public static final class Builder {
        private JsonField<InvitationAccessSummary> accessSummary = JsonField.missing();
        private String email;
        private OffsetDateTime expiresAt;
        private String inviterName;
        private Boolean isAccepted;
        private Boolean isDeclined;
        private Boolean isExpired;
        private String organizationName;
        private String organizationSlug;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access_summary} property.
         *
         * @param accessSummary the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder accessSummary(InvitationAccessSummary accessSummary) {
            this.accessSummary = JsonField.ofNullable(accessSummary);
            return this;
        }

        /**
         * The {@code email} property.
         *
         * @param email the value
         * @return this builder
         */
        public Builder email(String email) {
            this.email = email;
            return this;
        }

        /**
         * The {@code expires_at} property.
         *
         * @param expiresAt the value
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        /**
         * The {@code inviter_name} property.
         *
         * @param inviterName the value
         * @return this builder
         */
        public Builder inviterName(String inviterName) {
            this.inviterName = inviterName;
            return this;
        }

        /**
         * The {@code is_accepted} property.
         *
         * @param isAccepted the value
         * @return this builder
         */
        public Builder isAccepted(Boolean isAccepted) {
            this.isAccepted = isAccepted;
            return this;
        }

        /**
         * The {@code is_declined} property.
         *
         * @param isDeclined the value
         * @return this builder
         */
        public Builder isDeclined(Boolean isDeclined) {
            this.isDeclined = isDeclined;
            return this;
        }

        /**
         * The {@code is_expired} property.
         *
         * @param isExpired the value
         * @return this builder
         */
        public Builder isExpired(Boolean isExpired) {
            this.isExpired = isExpired;
            return this;
        }

        /**
         * The {@code organization_name} property.
         *
         * @param organizationName the value
         * @return this builder
         */
        public Builder organizationName(String organizationName) {
            this.organizationName = organizationName;
            return this;
        }

        /**
         * The {@code organization_slug} property.
         *
         * @param organizationSlug the value
         * @return this builder
         */
        public Builder organizationSlug(String organizationSlug) {
            this.organizationSlug = organizationSlug;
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
         * The {@code InvitationPreview}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InvitationPreview build() {
            Utils.checkRequired(email, "email");
            Utils.checkRequired(expiresAt, "expires_at");
            Utils.checkRequired(inviterName, "inviter_name");
            Utils.checkRequired(isAccepted, "is_accepted");
            Utils.checkRequired(isDeclined, "is_declined");
            Utils.checkRequired(isExpired, "is_expired");
            Utils.checkRequired(organizationName, "organization_name");
            Utils.checkRequired(organizationSlug, "organization_slug");
            return new InvitationPreview(this);
        }
    }

    /**
     * Parse {@code json} as {@code InvitationPreview}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InvitationPreview fromJson(String json) {
        return Utils.parse(json, InvitationPreview.class);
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
