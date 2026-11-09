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
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateAppInstanceCrdRequestBody {
    @JsonProperty("custom_domains")
    private List<AppInstanceCustomDomain> customDomains;

    @JsonProperty("parameters")
    private Object parameters;

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("template_name")
    private String templateName;

    @JsonProperty("template_version")
    private String templateVersion;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateAppInstanceCrdRequestBody() {}

    private CreateAppInstanceCrdRequestBody(Builder builder) {
        this.customDomains = Utils.copyList(builder.customDomains);
        this.parameters = builder.parameters;
        this.slug = builder.slug;
        this.templateName = builder.templateName;
        this.templateVersion = builder.templateVersion;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateAppInstanceCrdRequestBody}.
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
        builder.customDomains = Utils.mutableList(customDomains);
        builder.parameters = parameters;
        builder.slug = slug;
        builder.templateName = templateName;
        builder.templateVersion = templateVersion;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Custom domains to attach at install time, each to the template's public ContainerApp (a
     * <code>ContainerApp</code> component declaring <code>network.host</code>) it names. Optional,
     * at most 8.
     *
     * <p>An initial value: the operator adds them once, after which each app's Network tab owns its
     * list. Each must be covered by a verified domain (Organization → Domains) and not be used by
     * another app, exactly as on the Network tab.
     *
     * @return the value, empty when unset
     */
    public Optional<List<AppInstanceCustomDomain>> customDomains() {
        return Optional.ofNullable(customDomains);
    }

    /**
     * Concrete parameter values. Keys must match <code>AppTemplate.spec.parameters[*].name</code>.
     * Validation against the declared parameter schema happens in the operator.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> parameters() {
        return Optional.ofNullable(parameters);
    }

    /**
     * DNS-1123 slug — also the CRD object name in the org namespace, and the initial display name
     * (override later via <code>PATCH .../app-instances/{slug}</code>).
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
    }

    /**
     * Name of the <code>AppTemplate</code> to instantiate.
     *
     * @return the value, never null
     */
    public String templateName() {
        return Utils.required(templateName, "template_name");
    }

    /**
     * Semver version declared in <code>AppTemplate.spec.metadata.version</code>.
     *
     * @return the value, never null
     */
    public String templateVersion() {
        return Utils.required(templateVersion, "template_version");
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
        CreateAppInstanceCrdRequestBody that = (CreateAppInstanceCrdRequestBody) o;
        return Objects.equals(customDomains, that.customDomains)
                && Objects.equals(parameters, that.parameters)
                && Objects.equals(slug, that.slug)
                && Objects.equals(templateName, that.templateName)
                && Objects.equals(templateVersion, that.templateVersion)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                customDomains,
                parameters,
                slug,
                templateName,
                templateVersion,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateAppInstanceCrdRequestBody{"
                + "customDomains="
                + customDomains
                + ", parameters="
                + parameters
                + ", slug="
                + slug
                + ", templateName="
                + templateName
                + ", templateVersion="
                + templateVersion
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateAppInstanceCrdRequestBody}. */
    public static final class Builder {
        private List<AppInstanceCustomDomain> customDomains;
        private Object parameters;
        private String slug;
        private String templateName;
        private String templateVersion;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Custom domains to attach at install time, each to the template's public ContainerApp (a
         * <code>ContainerApp</code> component declaring <code>network.host</code>) it names.
         * Optional, at most 8.
         *
         * <p>An initial value: the operator adds them once, after which each app's Network tab owns
         * its list. Each must be covered by a verified domain (Organization → Domains) and not be
         * used by another app, exactly as on the Network tab.
         *
         * @param customDomains the value
         * @return this builder
         */
        public Builder customDomains(List<AppInstanceCustomDomain> customDomains) {
            this.customDomains = Utils.mutableList(customDomains);
            return this;
        }

        /**
         * Adds an item to {@code custom_domains}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCustomDomainsItem(AppInstanceCustomDomain item) {
            if (this.customDomains == null) {
                this.customDomains = new ArrayList<>();
            }
            this.customDomains.add(item);
            return this;
        }

        /**
         * Concrete parameter values. Keys must match <code>AppTemplate.spec.parameters[*].name
         * </code>. Validation against the declared parameter schema happens in the operator.
         *
         * @param parameters the value
         * @return this builder
         */
        public Builder parameters(Object parameters) {
            this.parameters = parameters;
            return this;
        }

        /**
         * DNS-1123 slug — also the CRD object name in the org namespace, and the initial display
         * name (override later via <code>PATCH .../app-instances/{slug}</code>).
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
            return this;
        }

        /**
         * Name of the <code>AppTemplate</code> to instantiate.
         *
         * @param templateName the value
         * @return this builder
         */
        public Builder templateName(String templateName) {
            this.templateName = templateName;
            return this;
        }

        /**
         * Semver version declared in <code>AppTemplate.spec.metadata.version</code>.
         *
         * @param templateVersion the value
         * @return this builder
         */
        public Builder templateVersion(String templateVersion) {
            this.templateVersion = templateVersion;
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
         * The {@code CreateAppInstanceCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateAppInstanceCrdRequestBody build() {
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(templateName, "template_name");
            Utils.checkRequired(templateVersion, "template_version");
            return new CreateAppInstanceCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateAppInstanceCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateAppInstanceCrdRequestBody fromJson(String json) {
        return Utils.parse(json, CreateAppInstanceCrdRequestBody.class);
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
