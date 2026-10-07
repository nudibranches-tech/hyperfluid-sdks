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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Security policy applied to every email, regardless of transport. Verdicts from SPF/DKIM/DMARC are
 * always surfaced in attachment metadata so downstream consumers can apply their own policy on top
 * of whatever the pipeline enforces.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InboundEmailSecurityConfig {
    @JsonProperty("allowed_content_types")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> allowedContentTypes = JsonField.missing();

    @JsonProperty("antivirus")
    private AntivirusConfig antivirus;

    @JsonProperty("auth_policy")
    private EmailAuthPolicy authPolicy;

    @JsonProperty("blocked_content_types")
    private List<String> blockedContentTypes;

    @JsonProperty("max_attachment_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> maxAttachmentBytes = JsonField.missing();

    @JsonProperty("max_email_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> maxEmailBytes = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InboundEmailSecurityConfig() {}

    private InboundEmailSecurityConfig(Builder builder) {
        this.allowedContentTypes = builder.allowedContentTypes.map(Utils::copyList);
        this.antivirus = builder.antivirus;
        this.authPolicy = builder.authPolicy;
        this.blockedContentTypes = Utils.copyList(builder.blockedContentTypes);
        this.maxAttachmentBytes = builder.maxAttachmentBytes;
        this.maxEmailBytes = builder.maxEmailBytes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InboundEmailSecurityConfig}.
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
        builder.allowedContentTypes = allowedContentTypes.map(Utils::mutableList);
        builder.antivirus = antivirus;
        builder.authPolicy = authPolicy;
        builder.blockedContentTypes = Utils.mutableList(blockedContentTypes);
        builder.maxAttachmentBytes = maxAttachmentBytes;
        builder.maxEmailBytes = maxEmailBytes;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * If set, only these MIME content-types are accepted. Takes precedence over <code>
     * blocked_content_types</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> allowedContentTypes() {
        return allowedContentTypes.asOptional();
    }

    /**
     * The {@code antivirus} property.
     *
     * @return the value, empty when unset
     */
    public Optional<AntivirusConfig> antivirus() {
        return Optional.ofNullable(antivirus);
    }

    /**
     * The {@code auth_policy} property.
     *
     * @return the value, empty when unset
     */
    public Optional<EmailAuthPolicy> authPolicy() {
        return Optional.ofNullable(authPolicy);
    }

    /**
     * MIME content-types that are always rejected (e.g. <code>["application/x-msdownload"]</code>).
     * Matched as a prefix so <code>"application/x-"</code> blocks all <code>application/x-*</code>
     * types.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> blockedContentTypes() {
        return Optional.ofNullable(blockedContentTypes);
    }

    /**
     * Maximum size in bytes for a single attachment. <code>null</code> = unlimited.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> maxAttachmentBytes() {
        return maxAttachmentBytes.asOptional();
    }

    /**
     * Maximum total raw email size in bytes. <code>null</code> = unlimited.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> maxEmailBytes() {
        return maxEmailBytes.asOptional();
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
        InboundEmailSecurityConfig that = (InboundEmailSecurityConfig) o;
        return Objects.equals(allowedContentTypes, that.allowedContentTypes)
                && Objects.equals(antivirus, that.antivirus)
                && Objects.equals(authPolicy, that.authPolicy)
                && Objects.equals(blockedContentTypes, that.blockedContentTypes)
                && Objects.equals(maxAttachmentBytes, that.maxAttachmentBytes)
                && Objects.equals(maxEmailBytes, that.maxEmailBytes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowedContentTypes,
                antivirus,
                authPolicy,
                blockedContentTypes,
                maxAttachmentBytes,
                maxEmailBytes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "InboundEmailSecurityConfig{"
                + "allowedContentTypes="
                + allowedContentTypes
                + ", antivirus="
                + antivirus
                + ", authPolicy="
                + authPolicy
                + ", blockedContentTypes="
                + blockedContentTypes
                + ", maxAttachmentBytes="
                + maxAttachmentBytes
                + ", maxEmailBytes="
                + maxEmailBytes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InboundEmailSecurityConfig}. */
    public static final class Builder {
        private JsonField<List<String>> allowedContentTypes = JsonField.missing();
        private AntivirusConfig antivirus;
        private EmailAuthPolicy authPolicy;
        private List<String> blockedContentTypes;
        private JsonField<Long> maxAttachmentBytes = JsonField.missing();
        private JsonField<Long> maxEmailBytes = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * If set, only these MIME content-types are accepted. Takes precedence over <code>
         * blocked_content_types</code>.
         *
         * @param allowedContentTypes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder allowedContentTypes(List<String> allowedContentTypes) {
            this.allowedContentTypes = JsonField.ofNullable(Utils.mutableList(allowedContentTypes));
            return this;
        }

        /**
         * Adds an item to {@code allowed_content_types}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowedContentTypesItem(String item) {
            List<String> items = this.allowedContentTypes.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.allowedContentTypes = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code antivirus} property.
         *
         * @param antivirus the value
         * @return this builder
         */
        public Builder antivirus(AntivirusConfig antivirus) {
            this.antivirus = antivirus;
            return this;
        }

        /**
         * The {@code auth_policy} property.
         *
         * @param authPolicy the value
         * @return this builder
         */
        public Builder authPolicy(EmailAuthPolicy authPolicy) {
            this.authPolicy = authPolicy;
            return this;
        }

        /**
         * MIME content-types that are always rejected (e.g. <code>["application/x-msdownload"]
         * </code>). Matched as a prefix so <code>"application/x-"</code> blocks all <code>
         * application/x-*</code> types.
         *
         * @param blockedContentTypes the value
         * @return this builder
         */
        public Builder blockedContentTypes(List<String> blockedContentTypes) {
            this.blockedContentTypes = Utils.mutableList(blockedContentTypes);
            return this;
        }

        /**
         * Adds an item to {@code blocked_content_types}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBlockedContentTypesItem(String item) {
            if (this.blockedContentTypes == null) {
                this.blockedContentTypes = new ArrayList<>();
            }
            this.blockedContentTypes.add(item);
            return this;
        }

        /**
         * Maximum size in bytes for a single attachment. <code>null</code> = unlimited.
         *
         * @param maxAttachmentBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxAttachmentBytes(Long maxAttachmentBytes) {
            this.maxAttachmentBytes = JsonField.ofNullable(maxAttachmentBytes);
            return this;
        }

        /**
         * Maximum total raw email size in bytes. <code>null</code> = unlimited.
         *
         * @param maxEmailBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxEmailBytes(Long maxEmailBytes) {
            this.maxEmailBytes = JsonField.ofNullable(maxEmailBytes);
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
         * The {@code InboundEmailSecurityConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InboundEmailSecurityConfig build() {
            return new InboundEmailSecurityConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code InboundEmailSecurityConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InboundEmailSecurityConfig fromJson(String json) {
        return Utils.parse(json, InboundEmailSecurityConfig.class);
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
