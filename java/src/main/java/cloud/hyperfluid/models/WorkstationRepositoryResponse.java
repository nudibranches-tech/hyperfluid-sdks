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
 * One repository of a workstation, as the console shows it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WorkstationRepositoryResponse {
    @JsonProperty("dir")
    private String dir;

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> id = JsonField.missing();

    @JsonProperty("is_primary")
    private Boolean isPrimary;

    @JsonProperty("provider")
    private String provider;

    @JsonProperty("repo_ref")
    private String repoRef;

    @JsonProperty("url")
    private String url;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkstationRepositoryResponse() {}

    private WorkstationRepositoryResponse(Builder builder) {
        this.dir = builder.dir;
        this.id = builder.id;
        this.isPrimary = builder.isPrimary;
        this.provider = builder.provider;
        this.repoRef = builder.repoRef;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkstationRepositoryResponse}.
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
        builder.dir = dir;
        builder.id = id;
        builder.isPrimary = isPrimary;
        builder.provider = provider;
        builder.repoRef = repoRef;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Directory the repo is cloned into, relative to <code>/workspace</code>. This is the value to
     * pass as the <code>repo</code> parameter on the git and file endpoints.
     *
     * @return the value, never null
     */
    public String dir() {
        return Utils.required(dir, "dir");
    }

    /**
     * <code>null</code> for the primary repository: it has no row of its own and cannot be removed
     * (it is the workstation's identity, fixed at create time).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> id() {
        return id.asOptional();
    }

    /**
     * The {@code is_primary} property.
     *
     * @return the value, never null
     */
    public Boolean isPrimary() {
        return Utils.required(isPrimary, "is_primary");
    }

    /**
     * The {@code provider} property.
     *
     * @return the value, never null
     */
    public String provider() {
        return Utils.required(provider, "provider");
    }

    /**
     * The {@code repo_ref} property.
     *
     * @return the value, never null
     */
    public String repoRef() {
        return Utils.required(repoRef, "repo_ref");
    }

    /**
     * The {@code url} property.
     *
     * @return the value, never null
     */
    public String url() {
        return Utils.required(url, "url");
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
        WorkstationRepositoryResponse that = (WorkstationRepositoryResponse) o;
        return Objects.equals(dir, that.dir)
                && Objects.equals(id, that.id)
                && Objects.equals(isPrimary, that.isPrimary)
                && Objects.equals(provider, that.provider)
                && Objects.equals(repoRef, that.repoRef)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dir, id, isPrimary, provider, repoRef, url, additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkstationRepositoryResponse{"
                + "dir="
                + dir
                + ", id="
                + id
                + ", isPrimary="
                + isPrimary
                + ", provider="
                + provider
                + ", repoRef="
                + repoRef
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkstationRepositoryResponse}. */
    public static final class Builder {
        private String dir;
        private JsonField<UUID> id = JsonField.missing();
        private Boolean isPrimary;
        private String provider;
        private String repoRef;
        private String url;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Directory the repo is cloned into, relative to <code>/workspace</code>. This is the value
         * to pass as the <code>repo</code> parameter on the git and file endpoints.
         *
         * @param dir the value
         * @return this builder
         */
        public Builder dir(String dir) {
            this.dir = dir;
            return this;
        }

        /**
         * <code>null</code> for the primary repository: it has no row of its own and cannot be
         * removed (it is the workstation's identity, fixed at create time).
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * The {@code is_primary} property.
         *
         * @param isPrimary the value
         * @return this builder
         */
        public Builder isPrimary(Boolean isPrimary) {
            this.isPrimary = isPrimary;
            return this;
        }

        /**
         * The {@code provider} property.
         *
         * @param provider the value
         * @return this builder
         */
        public Builder provider(String provider) {
            this.provider = provider;
            return this;
        }

        /**
         * The {@code repo_ref} property.
         *
         * @param repoRef the value
         * @return this builder
         */
        public Builder repoRef(String repoRef) {
            this.repoRef = repoRef;
            return this;
        }

        /**
         * The {@code url} property.
         *
         * @param url the value
         * @return this builder
         */
        public Builder url(String url) {
            this.url = url;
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
         * The {@code WorkstationRepositoryResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkstationRepositoryResponse build() {
            Utils.checkRequired(dir, "dir");
            Utils.checkRequired(isPrimary, "is_primary");
            Utils.checkRequired(provider, "provider");
            Utils.checkRequired(repoRef, "repo_ref");
            Utils.checkRequired(url, "url");
            return new WorkstationRepositoryResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkstationRepositoryResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkstationRepositoryResponse fromJson(String json) {
        return Utils.parse(json, WorkstationRepositoryResponse.class);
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
