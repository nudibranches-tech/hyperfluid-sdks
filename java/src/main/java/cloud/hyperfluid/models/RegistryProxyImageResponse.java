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

/**
 * One manifest a proxy cached, with where it came from.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RegistryProxyImageResponse {
    @JsonProperty("digest")
    private String digest;

    @JsonProperty("first_synced_at")
    private OffsetDateTime firstSyncedAt;

    @JsonProperty("last_synced_at")
    private OffsetDateTime lastSyncedAt;

    @JsonProperty("pull_reference")
    private String pullReference;

    @JsonProperty("repository")
    private String repository;

    @JsonProperty("scan")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ScanSummary> scan = JsonField.missing();

    @JsonProperty("source")
    private String source;

    @JsonProperty("tag")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tag = JsonField.missing();

    @JsonProperty("upstream_reference")
    private String upstreamReference;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RegistryProxyImageResponse() {}

    private RegistryProxyImageResponse(Builder builder) {
        this.digest = builder.digest;
        this.firstSyncedAt = builder.firstSyncedAt;
        this.lastSyncedAt = builder.lastSyncedAt;
        this.pullReference = builder.pullReference;
        this.repository = builder.repository;
        this.scan = builder.scan;
        this.source = builder.source;
        this.tag = builder.tag;
        this.upstreamReference = builder.upstreamReference;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RegistryProxyImageResponse}.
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
        builder.digest = digest;
        builder.firstSyncedAt = firstSyncedAt;
        builder.lastSyncedAt = lastSyncedAt;
        builder.pullReference = pullReference;
        builder.repository = repository;
        builder.scan = scan;
        builder.source = source;
        builder.tag = tag;
        builder.upstreamReference = upstreamReference;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code digest} property.
     *
     * @return the value, never null
     */
    public String digest() {
        return Utils.required(digest, "digest");
    }

    /**
     * The {@code first_synced_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime firstSyncedAt() {
        return Utils.required(firstSyncedAt, "first_synced_at");
    }

    /**
     * The {@code last_synced_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime lastSyncedAt() {
        return Utils.required(lastSyncedAt, "last_synced_at");
    }

    /**
     * The reference that pulls it through the platform registry.
     *
     * @return the value, never null
     */
    public String pullReference() {
        return Utils.required(pullReference, "pull_reference");
    }

    /**
     * Repository path on the upstream (<code>library/nginx</code>).
     *
     * @return the value, never null
     */
    public String repository() {
        return Utils.required(repository, "repository");
    }

    /**
     * The {@code scan} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ScanSummary> scan() {
        return scan.asOptional();
    }

    /**
     * <code>pull</code> (a client pulled it) or <code>mirror</code> (the warm-up fetched it).
     *
     * @return the value, never null
     */
    public String source() {
        return Utils.required(source, "source");
    }

    /**
     * Last tag it was reached by; absent when only ever pulled by digest.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tag() {
        return tag.asOptional();
    }

    /**
     * Where it comes from: <code>docker.io/library/nginx:1.27</code>.
     *
     * @return the value, never null
     */
    public String upstreamReference() {
        return Utils.required(upstreamReference, "upstream_reference");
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
        RegistryProxyImageResponse that = (RegistryProxyImageResponse) o;
        return Objects.equals(digest, that.digest)
                && Objects.equals(firstSyncedAt, that.firstSyncedAt)
                && Objects.equals(lastSyncedAt, that.lastSyncedAt)
                && Objects.equals(pullReference, that.pullReference)
                && Objects.equals(repository, that.repository)
                && Objects.equals(scan, that.scan)
                && Objects.equals(source, that.source)
                && Objects.equals(tag, that.tag)
                && Objects.equals(upstreamReference, that.upstreamReference)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                digest,
                firstSyncedAt,
                lastSyncedAt,
                pullReference,
                repository,
                scan,
                source,
                tag,
                upstreamReference,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RegistryProxyImageResponse{"
                + "digest="
                + digest
                + ", firstSyncedAt="
                + firstSyncedAt
                + ", lastSyncedAt="
                + lastSyncedAt
                + ", pullReference="
                + pullReference
                + ", repository="
                + repository
                + ", scan="
                + scan
                + ", source="
                + source
                + ", tag="
                + tag
                + ", upstreamReference="
                + upstreamReference
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RegistryProxyImageResponse}. */
    public static final class Builder {
        private String digest;
        private OffsetDateTime firstSyncedAt;
        private OffsetDateTime lastSyncedAt;
        private String pullReference;
        private String repository;
        private JsonField<ScanSummary> scan = JsonField.missing();
        private String source;
        private JsonField<String> tag = JsonField.missing();
        private String upstreamReference;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code digest} property.
         *
         * @param digest the value
         * @return this builder
         */
        public Builder digest(String digest) {
            this.digest = digest;
            return this;
        }

        /**
         * The {@code first_synced_at} property.
         *
         * @param firstSyncedAt the value
         * @return this builder
         */
        public Builder firstSyncedAt(OffsetDateTime firstSyncedAt) {
            this.firstSyncedAt = firstSyncedAt;
            return this;
        }

        /**
         * The {@code last_synced_at} property.
         *
         * @param lastSyncedAt the value
         * @return this builder
         */
        public Builder lastSyncedAt(OffsetDateTime lastSyncedAt) {
            this.lastSyncedAt = lastSyncedAt;
            return this;
        }

        /**
         * The reference that pulls it through the platform registry.
         *
         * @param pullReference the value
         * @return this builder
         */
        public Builder pullReference(String pullReference) {
            this.pullReference = pullReference;
            return this;
        }

        /**
         * Repository path on the upstream (<code>library/nginx</code>).
         *
         * @param repository the value
         * @return this builder
         */
        public Builder repository(String repository) {
            this.repository = repository;
            return this;
        }

        /**
         * The {@code scan} property.
         *
         * @param scan the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scan(ScanSummary scan) {
            this.scan = JsonField.ofNullable(scan);
            return this;
        }

        /**
         * <code>pull</code> (a client pulled it) or <code>mirror</code> (the warm-up fetched it).
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        /**
         * Last tag it was reached by; absent when only ever pulled by digest.
         *
         * @param tag the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tag(String tag) {
            this.tag = JsonField.ofNullable(tag);
            return this;
        }

        /**
         * Where it comes from: <code>docker.io/library/nginx:1.27</code>.
         *
         * @param upstreamReference the value
         * @return this builder
         */
        public Builder upstreamReference(String upstreamReference) {
            this.upstreamReference = upstreamReference;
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
         * The {@code RegistryProxyImageResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RegistryProxyImageResponse build() {
            Utils.checkRequired(digest, "digest");
            Utils.checkRequired(firstSyncedAt, "first_synced_at");
            Utils.checkRequired(lastSyncedAt, "last_synced_at");
            Utils.checkRequired(pullReference, "pull_reference");
            Utils.checkRequired(repository, "repository");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(upstreamReference, "upstream_reference");
            return new RegistryProxyImageResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RegistryProxyImageResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RegistryProxyImageResponse fromJson(String json) {
        return Utils.parse(json, RegistryProxyImageResponse.class);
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
