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
 * A repository the user can pick to clone into a dev-workstation.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ScmRepository {
    @JsonProperty("clone_url")
    private String cloneUrl;

    @JsonProperty("default_branch")
    private String defaultBranch;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("full_name")
    private String fullName;

    @JsonProperty("html_url")
    private String htmlUrl;

    @JsonProperty("private")
    private Boolean private_;

    @JsonProperty("updated_at")
    private String updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ScmRepository() {}

    private ScmRepository(Builder builder) {
        this.cloneUrl = builder.cloneUrl;
        this.defaultBranch = builder.defaultBranch;
        this.description = builder.description;
        this.fullName = builder.fullName;
        this.htmlUrl = builder.htmlUrl;
        this.private_ = builder.private_;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ScmRepository}.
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
        builder.description = description;
        builder.fullName = fullName;
        builder.htmlUrl = htmlUrl;
        builder.private_ = private_;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * HTTPS clone URL, ready to use as the workstation's <code>repo_url</code>. Built server-side
     * from an origin the console validated — github.com for a GitHub credential, the credential's
     * own instance for GitLab — because a self-managed GitLab is only knowable from the credential,
     * and because this string decides what a workstation fetches and offers its token to.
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
     * Short description for the picker subtitle, if the SCM has one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Canonical path identifier: <code>owner/name</code> on GitHub, and the full <code>
     * group/subgroup/project</code> path on GitLab, where namespaces nest. Pass it back verbatim as
     * the <code>repo</code> parameter of the branches endpoint.
     *
     * @return the value, never null
     */
    public String fullName() {
        return Utils.required(fullName, "full_name");
    }

    /**
     * Browsable URL on the forge the credential points at, behind the picker's open-in-a-new-tab
     * link.
     *
     * @return the value, never null
     */
    public String htmlUrl() {
        return Utils.required(htmlUrl, "html_url");
    }

    /**
     * The {@code private} property.
     *
     * @return the value, never null
     */
    public Boolean private_() {
        return Utils.required(private_, "private");
    }

    /**
     * ISO-8601 timestamp of the last push, used to sort and label the picker rows ("Updated 3 days
     * ago").
     *
     * @return the value, never null
     */
    public String updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        ScmRepository that = (ScmRepository) o;
        return Objects.equals(cloneUrl, that.cloneUrl)
                && Objects.equals(defaultBranch, that.defaultBranch)
                && Objects.equals(description, that.description)
                && Objects.equals(fullName, that.fullName)
                && Objects.equals(htmlUrl, that.htmlUrl)
                && Objects.equals(private_, that.private_)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cloneUrl,
                defaultBranch,
                description,
                fullName,
                htmlUrl,
                private_,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ScmRepository{"
                + "cloneUrl="
                + cloneUrl
                + ", defaultBranch="
                + defaultBranch
                + ", description="
                + description
                + ", fullName="
                + fullName
                + ", htmlUrl="
                + htmlUrl
                + ", private_="
                + private_
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ScmRepository}. */
    public static final class Builder {
        private String cloneUrl;
        private String defaultBranch;
        private JsonField<String> description = JsonField.missing();
        private String fullName;
        private String htmlUrl;
        private Boolean private_;
        private String updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * HTTPS clone URL, ready to use as the workstation's <code>repo_url</code>. Built
         * server-side from an origin the console validated — github.com for a GitHub credential,
         * the credential's own instance for GitLab — because a self-managed GitLab is only knowable
         * from the credential, and because this string decides what a workstation fetches and
         * offers its token to.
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
         * Short description for the picker subtitle, if the SCM has one.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Canonical path identifier: <code>owner/name</code> on GitHub, and the full <code>
         * group/subgroup/project</code> path on GitLab, where namespaces nest. Pass it back
         * verbatim as the <code>repo</code> parameter of the branches endpoint.
         *
         * @param fullName the value
         * @return this builder
         */
        public Builder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        /**
         * Browsable URL on the forge the credential points at, behind the picker's
         * open-in-a-new-tab link.
         *
         * @param htmlUrl the value
         * @return this builder
         */
        public Builder htmlUrl(String htmlUrl) {
            this.htmlUrl = htmlUrl;
            return this;
        }

        /**
         * The {@code private} property.
         *
         * @param private_ the value
         * @return this builder
         */
        public Builder private_(Boolean private_) {
            this.private_ = private_;
            return this;
        }

        /**
         * ISO-8601 timestamp of the last push, used to sort and label the picker rows ("Updated 3
         * days ago").
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code ScmRepository}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ScmRepository build() {
            Utils.checkRequired(cloneUrl, "clone_url");
            Utils.checkRequired(defaultBranch, "default_branch");
            Utils.checkRequired(fullName, "full_name");
            Utils.checkRequired(htmlUrl, "html_url");
            Utils.checkRequired(private_, "private");
            Utils.checkRequired(updatedAt, "updated_at");
            return new ScmRepository(this);
        }
    }

    /**
     * Parse {@code json} as {@code ScmRepository}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ScmRepository fromJson(String json) {
        return Utils.parse(json, ScmRepository.class);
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
