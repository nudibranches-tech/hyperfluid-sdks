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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DownloadResponse {
    @JsonProperty("arch")
    private String arch;

    @JsonProperty("download_url")
    private String downloadUrl;

    @JsonProperty("filename")
    private String filename;

    @JsonProperty("os")
    private String os;

    @JsonProperty("protocols")
    private List<String> protocols;

    @JsonProperty("shasum")
    private String shasum;

    @JsonProperty("shasums_signature_url")
    private String shasumsSignatureUrl;

    @JsonProperty("shasums_url")
    private String shasumsUrl;

    @JsonProperty("signing_keys")
    private SigningKeys signingKeys;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DownloadResponse() {}

    private DownloadResponse(Builder builder) {
        this.arch = builder.arch;
        this.downloadUrl = builder.downloadUrl;
        this.filename = builder.filename;
        this.os = builder.os;
        this.protocols = Utils.copyList(builder.protocols);
        this.shasum = builder.shasum;
        this.shasumsSignatureUrl = builder.shasumsSignatureUrl;
        this.shasumsUrl = builder.shasumsUrl;
        this.signingKeys = builder.signingKeys;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DownloadResponse}.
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
        builder.arch = arch;
        builder.downloadUrl = downloadUrl;
        builder.filename = filename;
        builder.os = os;
        builder.protocols = Utils.mutableList(protocols);
        builder.shasum = shasum;
        builder.shasumsSignatureUrl = shasumsSignatureUrl;
        builder.shasumsUrl = shasumsUrl;
        builder.signingKeys = signingKeys;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code arch} property.
     *
     * @return the value, never null
     */
    public String arch() {
        return Utils.required(arch, "arch");
    }

    /**
     * Root-relative; Terraform resolves it against the registry host it queried.
     *
     * @return the value, never null
     */
    public String downloadUrl() {
        return Utils.required(downloadUrl, "download_url");
    }

    /**
     * The {@code filename} property.
     *
     * @return the value, never null
     */
    public String filename() {
        return Utils.required(filename, "filename");
    }

    /**
     * The {@code os} property.
     *
     * @return the value, never null
     */
    public String os() {
        return Utils.required(os, "os");
    }

    /**
     * The {@code protocols} property.
     *
     * @return the value, never null
     */
    public List<String> protocols() {
        return Utils.required(protocols, "protocols");
    }

    /**
     * The {@code shasum} property.
     *
     * @return the value, never null
     */
    public String shasum() {
        return Utils.required(shasum, "shasum");
    }

    /**
     * The {@code shasums_signature_url} property.
     *
     * @return the value, never null
     */
    public String shasumsSignatureUrl() {
        return Utils.required(shasumsSignatureUrl, "shasums_signature_url");
    }

    /**
     * The {@code shasums_url} property.
     *
     * @return the value, never null
     */
    public String shasumsUrl() {
        return Utils.required(shasumsUrl, "shasums_url");
    }

    /**
     * The {@code signing_keys} property.
     *
     * @return the value, never null
     */
    public SigningKeys signingKeys() {
        return Utils.required(signingKeys, "signing_keys");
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
        DownloadResponse that = (DownloadResponse) o;
        return Objects.equals(arch, that.arch)
                && Objects.equals(downloadUrl, that.downloadUrl)
                && Objects.equals(filename, that.filename)
                && Objects.equals(os, that.os)
                && Objects.equals(protocols, that.protocols)
                && Objects.equals(shasum, that.shasum)
                && Objects.equals(shasumsSignatureUrl, that.shasumsSignatureUrl)
                && Objects.equals(shasumsUrl, that.shasumsUrl)
                && Objects.equals(signingKeys, that.signingKeys)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                arch,
                downloadUrl,
                filename,
                os,
                protocols,
                shasum,
                shasumsSignatureUrl,
                shasumsUrl,
                signingKeys,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DownloadResponse{"
                + "arch="
                + arch
                + ", downloadUrl="
                + downloadUrl
                + ", filename="
                + filename
                + ", os="
                + os
                + ", protocols="
                + protocols
                + ", shasum="
                + shasum
                + ", shasumsSignatureUrl="
                + shasumsSignatureUrl
                + ", shasumsUrl="
                + shasumsUrl
                + ", signingKeys="
                + signingKeys
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DownloadResponse}. */
    public static final class Builder {
        private String arch;
        private String downloadUrl;
        private String filename;
        private String os;
        private List<String> protocols;
        private String shasum;
        private String shasumsSignatureUrl;
        private String shasumsUrl;
        private SigningKeys signingKeys;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code arch} property.
         *
         * @param arch the value
         * @return this builder
         */
        public Builder arch(String arch) {
            this.arch = arch;
            return this;
        }

        /**
         * Root-relative; Terraform resolves it against the registry host it queried.
         *
         * @param downloadUrl the value
         * @return this builder
         */
        public Builder downloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }

        /**
         * The {@code filename} property.
         *
         * @param filename the value
         * @return this builder
         */
        public Builder filename(String filename) {
            this.filename = filename;
            return this;
        }

        /**
         * The {@code os} property.
         *
         * @param os the value
         * @return this builder
         */
        public Builder os(String os) {
            this.os = os;
            return this;
        }

        /**
         * The {@code protocols} property.
         *
         * @param protocols the value
         * @return this builder
         */
        public Builder protocols(List<String> protocols) {
            this.protocols = Utils.mutableList(protocols);
            return this;
        }

        /**
         * Adds an item to {@code protocols}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProtocolsItem(String item) {
            if (this.protocols == null) {
                this.protocols = new ArrayList<>();
            }
            this.protocols.add(item);
            return this;
        }

        /**
         * The {@code shasum} property.
         *
         * @param shasum the value
         * @return this builder
         */
        public Builder shasum(String shasum) {
            this.shasum = shasum;
            return this;
        }

        /**
         * The {@code shasums_signature_url} property.
         *
         * @param shasumsSignatureUrl the value
         * @return this builder
         */
        public Builder shasumsSignatureUrl(String shasumsSignatureUrl) {
            this.shasumsSignatureUrl = shasumsSignatureUrl;
            return this;
        }

        /**
         * The {@code shasums_url} property.
         *
         * @param shasumsUrl the value
         * @return this builder
         */
        public Builder shasumsUrl(String shasumsUrl) {
            this.shasumsUrl = shasumsUrl;
            return this;
        }

        /**
         * The {@code signing_keys} property.
         *
         * @param signingKeys the value
         * @return this builder
         */
        public Builder signingKeys(SigningKeys signingKeys) {
            this.signingKeys = signingKeys;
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
         * The {@code DownloadResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DownloadResponse build() {
            Utils.checkRequired(arch, "arch");
            Utils.checkRequired(downloadUrl, "download_url");
            Utils.checkRequired(filename, "filename");
            Utils.checkRequired(os, "os");
            Utils.checkRequired(protocols, "protocols");
            Utils.checkRequired(shasum, "shasum");
            Utils.checkRequired(shasumsSignatureUrl, "shasums_signature_url");
            Utils.checkRequired(shasumsUrl, "shasums_url");
            Utils.checkRequired(signingKeys, "signing_keys");
            return new DownloadResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DownloadResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DownloadResponse fromJson(String json) {
        return Utils.parse(json, DownloadResponse.class);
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
