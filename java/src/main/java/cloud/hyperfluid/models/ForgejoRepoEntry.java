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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * A repository in the org's in-cluster Forgejo.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ForgejoRepoEntry {
    @JsonProperty("clone_url")
    private String cloneUrl;

    @JsonProperty("default_branch")
    private String defaultBranch;

    @JsonProperty("full_name")
    private String fullName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ForgejoRepoEntry() {}

    private ForgejoRepoEntry(Builder builder) {
        this.cloneUrl = builder.cloneUrl;
        this.defaultBranch = builder.defaultBranch;
        this.fullName = builder.fullName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ForgejoRepoEntry}.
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
        builder.cloneUrl = cloneUrl;
        builder.defaultBranch = defaultBranch;
        builder.fullName = fullName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * In-cluster git clone URL. Feed this directly to the workstation's <code>repository.url</code>
     * — it routes to the forge over the cluster network with no external egress.
     *
     * <p>Shape: <code>
     * http://ca-{forge_container_app}.{forge_namespace}.svc.cluster.local:3000/{full_name}.git
     * </code>
     *
     * @return the value, never null
     */
    public String cloneUrl() {
        return Utils.required(cloneUrl, "clone_url");
    }

    /**
     * Default branch — pre-fills the branch picker as a sensible starting point.
     *
     * @return the value, never null
     */
    public String defaultBranch() {
        return Utils.required(defaultBranch, "default_branch");
    }

    /**
     * Canonical <code>owner/name</code> identifier (e.g. <code>default/my-service</code>).
     *
     * @return the value, never null
     */
    public String fullName() {
        return Utils.required(fullName, "full_name");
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
        ForgejoRepoEntry that = (ForgejoRepoEntry) o;
        return Objects.equals(cloneUrl, that.cloneUrl)
                && Objects.equals(defaultBranch, that.defaultBranch)
                && Objects.equals(fullName, that.fullName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cloneUrl, defaultBranch, fullName, additionalProperties);
    }

    @Override
    public String toString() {
        return "ForgejoRepoEntry{"
                + "cloneUrl="
                + cloneUrl
                + ", defaultBranch="
                + defaultBranch
                + ", fullName="
                + fullName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ForgejoRepoEntry}. */
    public static final class Builder {
        private String cloneUrl;
        private String defaultBranch;
        private String fullName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * In-cluster git clone URL. Feed this directly to the workstation's <code>repository.url
         * </code> — it routes to the forge over the cluster network with no external egress.
         *
         * <p>Shape: <code>
         * http://ca-{forge_container_app}.{forge_namespace}.svc.cluster.local:3000/{full_name}.git
         * </code>
         *
         * @param cloneUrl the value
         * @return this builder
         */
        public Builder cloneUrl(String cloneUrl) {
            this.cloneUrl = cloneUrl;
            return this;
        }

        /**
         * Default branch — pre-fills the branch picker as a sensible starting point.
         *
         * @param defaultBranch the value
         * @return this builder
         */
        public Builder defaultBranch(String defaultBranch) {
            this.defaultBranch = defaultBranch;
            return this;
        }

        /**
         * Canonical <code>owner/name</code> identifier (e.g. <code>default/my-service</code>).
         *
         * @param fullName the value
         * @return this builder
         */
        public Builder fullName(String fullName) {
            this.fullName = fullName;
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
         * The {@code ForgejoRepoEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ForgejoRepoEntry build() {
            Utils.checkRequired(cloneUrl, "clone_url");
            Utils.checkRequired(defaultBranch, "default_branch");
            Utils.checkRequired(fullName, "full_name");
            return new ForgejoRepoEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code ForgejoRepoEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ForgejoRepoEntry fromJson(String json) {
        return Utils.parse(json, ForgejoRepoEntry.class);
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
