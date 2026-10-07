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
import java.util.UUID;

/**
 * Response DTO for a <code>GithubRunner</code> pool CR, including live status for polling in the
 * UI.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GithubRunnerResponse {
    @JsonProperty("connection")
    private String connection;

    @JsonProperty("egress_mode")
    private GithubRunnerEgressModeDto egressMode;

    @JsonProperty("extra_egress_fqdns")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> extraEgressFqdns = JsonField.missing();

    @JsonProperty("flavor")
    private RunnerFlavorDto flavor;

    @JsonProperty("github_config_url")
    private String githubConfigUrl;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("max_runners")
    private Integer maxRunners;

    @JsonProperty("min_runners")
    private Integer minRunners;

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("resources")
    private RunnerResourcesDto resources;

    @JsonProperty("runner_group")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runnerGroup = JsonField.missing();

    @JsonProperty("runner_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runnerImage = JsonField.missing();

    @JsonProperty("runs_on")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runsOn = JsonField.missing();

    @JsonProperty("status")
    private GithubRunnerStatusResponse status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GithubRunnerResponse() {}

    private GithubRunnerResponse(Builder builder) {
        this.connection = builder.connection;
        this.egressMode = builder.egressMode;
        this.extraEgressFqdns = builder.extraEgressFqdns.map(Utils::copyList);
        this.flavor = builder.flavor;
        this.githubConfigUrl = builder.githubConfigUrl;
        this.harborId = builder.harborId;
        this.maxRunners = builder.maxRunners;
        this.minRunners = builder.minRunners;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.resources = builder.resources;
        this.runnerGroup = builder.runnerGroup;
        this.runnerImage = builder.runnerImage;
        this.runsOn = builder.runsOn;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GithubRunnerResponse}.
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
        builder.connection = connection;
        builder.egressMode = egressMode;
        builder.extraEgressFqdns = extraEgressFqdns.map(Utils::mutableList);
        builder.flavor = flavor;
        builder.githubConfigUrl = githubConfigUrl;
        builder.harborId = harborId;
        builder.maxRunners = maxRunners;
        builder.minRunners = minRunners;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.resources = resources;
        builder.runnerGroup = runnerGroup;
        builder.runnerImage = runnerImage;
        builder.runsOn = runsOn;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Leaf name of the <code>GithubConnection</code> backing this pool.
     *
     * @return the value, never null
     */
    public String connection() {
        return Utils.required(connection, "connection");
    }

    /**
     * The {@code egress_mode} property.
     *
     * @return the value, never null
     */
    public GithubRunnerEgressModeDto egressMode() {
        return Utils.required(egressMode, "egress_mode");
    }

    /**
     * Destinations allowed for this pool ON TOP of the mandatory GitHub Actions / registry preset
     * every runner gets — the user-editable half of the pool's egress policy.
     *
     * <p>Returned so a client can APPEND to it. Without it the only safe edit is to replace the
     * whole list, which means the user has to retype every entry to add one — and makes the "allow
     * this blocked destination" action on the pool's network tab impossible to write correctly.
     * <code>null</code> when the pool has no extras, which is how it is stored.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> extraEgressFqdns() {
        return extraEgressFqdns.asOptional();
    }

    /**
     * The {@code flavor} property.
     *
     * @return the value, never null
     */
    public RunnerFlavorDto flavor() {
        return Utils.required(flavor, "flavor");
    }

    /**
     * GitHub config URL the scale set registers against (<code>https://github.com/&lt;org&gt;
     * </code> or <code>https://github.com/&lt;owner&gt;/&lt;repo&gt;</code>).
     *
     * @return the value, never null
     */
    public String githubConfigUrl() {
        return Utils.required(githubConfigUrl, "github_config_url");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code max_runners} property.
     *
     * @return the value, never null
     */
    public Integer maxRunners() {
        return Utils.required(maxRunners, "max_runners");
    }

    /**
     * The {@code min_runners} property.
     *
     * @return the value, never null
     */
    public Integer minRunners() {
        return Utils.required(minRunners, "min_runners");
    }

    /**
     * CR <code>metadata.name</code>. The <code>runs-on:</code> target is <code>
     * status.runner_scale_set_name</code>, which the operator derives from this.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
     * The {@code resources} property.
     *
     * @return the value, never null
     */
    public RunnerResourcesDto resources() {
        return Utils.required(resources, "resources");
    }

    /**
     * The {@code runner_group} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runnerGroup() {
        return runnerGroup.asOptional();
    }

    /**
     * The {@code runner_image} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runnerImage() {
        return runnerImage.asOptional();
    }

    /**
     * The <code>runs-on:</code> name this pool was explicitly given, or <code>null</code> when it
     * uses the derived one. This is the *configured* value — what a form should round-trip; the
     * name actually registered with GitHub is <code>status.runner_scale_set_name</code>, which is
     * set either way and is what a workflow must use.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runsOn() {
        return runsOn.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public GithubRunnerStatusResponse status() {
        return Utils.required(status, "status");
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
        GithubRunnerResponse that = (GithubRunnerResponse) o;
        return Objects.equals(connection, that.connection)
                && Objects.equals(egressMode, that.egressMode)
                && Objects.equals(extraEgressFqdns, that.extraEgressFqdns)
                && Objects.equals(flavor, that.flavor)
                && Objects.equals(githubConfigUrl, that.githubConfigUrl)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(maxRunners, that.maxRunners)
                && Objects.equals(minRunners, that.minRunners)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(resources, that.resources)
                && Objects.equals(runnerGroup, that.runnerGroup)
                && Objects.equals(runnerImage, that.runnerImage)
                && Objects.equals(runsOn, that.runsOn)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                connection,
                egressMode,
                extraEgressFqdns,
                flavor,
                githubConfigUrl,
                harborId,
                maxRunners,
                minRunners,
                name,
                organizationId,
                resources,
                runnerGroup,
                runnerImage,
                runsOn,
                status,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "GithubRunnerResponse{"
                + "connection="
                + connection
                + ", egressMode="
                + egressMode
                + ", extraEgressFqdns="
                + extraEgressFqdns
                + ", flavor="
                + flavor
                + ", githubConfigUrl="
                + githubConfigUrl
                + ", harborId="
                + harborId
                + ", maxRunners="
                + maxRunners
                + ", minRunners="
                + minRunners
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", resources="
                + resources
                + ", runnerGroup="
                + runnerGroup
                + ", runnerImage="
                + runnerImage
                + ", runsOn="
                + runsOn
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GithubRunnerResponse}. */
    public static final class Builder {
        private String connection;
        private GithubRunnerEgressModeDto egressMode;
        private JsonField<List<String>> extraEgressFqdns = JsonField.missing();
        private RunnerFlavorDto flavor;
        private String githubConfigUrl;
        private UUID harborId;
        private Integer maxRunners;
        private Integer minRunners;
        private String name;
        private UUID organizationId;
        private RunnerResourcesDto resources;
        private JsonField<String> runnerGroup = JsonField.missing();
        private JsonField<String> runnerImage = JsonField.missing();
        private JsonField<String> runsOn = JsonField.missing();
        private GithubRunnerStatusResponse status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Leaf name of the <code>GithubConnection</code> backing this pool.
         *
         * @param connection the value
         * @return this builder
         */
        public Builder connection(String connection) {
            this.connection = connection;
            return this;
        }

        /**
         * The {@code egress_mode} property.
         *
         * @param egressMode the value
         * @return this builder
         */
        public Builder egressMode(GithubRunnerEgressModeDto egressMode) {
            this.egressMode = egressMode;
            return this;
        }

        /**
         * Destinations allowed for this pool ON TOP of the mandatory GitHub Actions / registry
         * preset every runner gets — the user-editable half of the pool's egress policy.
         *
         * <p>Returned so a client can APPEND to it. Without it the only safe edit is to replace the
         * whole list, which means the user has to retype every entry to add one — and makes the
         * "allow this blocked destination" action on the pool's network tab impossible to write
         * correctly. <code>null</code> when the pool has no extras, which is how it is stored.
         *
         * @param extraEgressFqdns the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder extraEgressFqdns(List<String> extraEgressFqdns) {
            this.extraEgressFqdns = JsonField.ofNullable(Utils.mutableList(extraEgressFqdns));
            return this;
        }

        /**
         * Adds an item to {@code extra_egress_fqdns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExtraEgressFqdnsItem(String item) {
            List<String> items = this.extraEgressFqdns.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.extraEgressFqdns = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code flavor} property.
         *
         * @param flavor the value
         * @return this builder
         */
        public Builder flavor(RunnerFlavorDto flavor) {
            this.flavor = flavor;
            return this;
        }

        /**
         * GitHub config URL the scale set registers against (<code>https://github.com/&lt;org&gt;
         * </code> or <code>https://github.com/&lt;owner&gt;/&lt;repo&gt;</code>).
         *
         * @param githubConfigUrl the value
         * @return this builder
         */
        public Builder githubConfigUrl(String githubConfigUrl) {
            this.githubConfigUrl = githubConfigUrl;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code max_runners} property.
         *
         * @param maxRunners the value
         * @return this builder
         */
        public Builder maxRunners(Integer maxRunners) {
            this.maxRunners = maxRunners;
            return this;
        }

        /**
         * The {@code min_runners} property.
         *
         * @param minRunners the value
         * @return this builder
         */
        public Builder minRunners(Integer minRunners) {
            this.minRunners = minRunners;
            return this;
        }

        /**
         * CR <code>metadata.name</code>. The <code>runs-on:</code> target is <code>
         * status.runner_scale_set_name</code>, which the operator derives from this.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * The {@code resources} property.
         *
         * @param resources the value
         * @return this builder
         */
        public Builder resources(RunnerResourcesDto resources) {
            this.resources = resources;
            return this;
        }

        /**
         * The {@code runner_group} property.
         *
         * @param runnerGroup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runnerGroup(String runnerGroup) {
            this.runnerGroup = JsonField.ofNullable(runnerGroup);
            return this;
        }

        /**
         * The {@code runner_image} property.
         *
         * @param runnerImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runnerImage(String runnerImage) {
            this.runnerImage = JsonField.ofNullable(runnerImage);
            return this;
        }

        /**
         * The <code>runs-on:</code> name this pool was explicitly given, or <code>null</code> when
         * it uses the derived one. This is the *configured* value — what a form should round-trip;
         * the name actually registered with GitHub is <code>status.runner_scale_set_name</code>,
         * which is set either way and is what a workflow must use.
         *
         * @param runsOn the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runsOn(String runsOn) {
            this.runsOn = JsonField.ofNullable(runsOn);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(GithubRunnerStatusResponse status) {
            this.status = status;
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
         * The {@code GithubRunnerResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GithubRunnerResponse build() {
            Utils.checkRequired(connection, "connection");
            Utils.checkRequired(egressMode, "egress_mode");
            Utils.checkRequired(flavor, "flavor");
            Utils.checkRequired(githubConfigUrl, "github_config_url");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(maxRunners, "max_runners");
            Utils.checkRequired(minRunners, "min_runners");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(resources, "resources");
            Utils.checkRequired(status, "status");
            return new GithubRunnerResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code GithubRunnerResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GithubRunnerResponse fromJson(String json) {
        return Utils.parse(json, GithubRunnerResponse.class);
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
