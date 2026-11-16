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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentResponse {
    @JsonProperty("allow_platform_tools")
    private Boolean allowPlatformTools;

    @JsonProperty("budgets")
    private AiAgentBudgetsDto budgets;

    @JsonProperty("context")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> context = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("data_sources")
    private List<AiAgentDataSourceDto> dataSources;

    @JsonProperty("decisions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentDecisionsDto> decisions = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("desired_state")
    private AiAgentDesiredStateDto desiredState;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("inference")
    private AiAgentInferenceDto inference;

    @JsonProperty("interfaces")
    private List<String> interfaces;

    @JsonProperty("mail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentMailDto> mail = JsonField.missing();

    @JsonProperty("mission")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> mission = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("owner_user_id")
    private String ownerUserId;

    @JsonProperty("question_set")
    private List<String> questionSet;

    @JsonProperty("service_account_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> serviceAccountId = JsonField.missing();

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("speciality")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> speciality = JsonField.missing();

    @JsonProperty("status")
    private AiAgentStatusResponse status;

    @JsonProperty("subagent_of")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> subagentOf = JsonField.missing();

    @JsonProperty("system_prompt")
    private String systemPrompt;

    @JsonProperty("tools")
    private List<String> tools;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentResponse() {}

    private AiAgentResponse(Builder builder) {
        this.allowPlatformTools = builder.allowPlatformTools;
        this.budgets = builder.budgets;
        this.context = builder.context;
        this.createdAt = builder.createdAt;
        this.dataSources = Utils.copyList(builder.dataSources);
        this.decisions = builder.decisions;
        this.description = builder.description;
        this.desiredState = builder.desiredState;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.inference = builder.inference;
        this.interfaces = Utils.copyList(builder.interfaces);
        this.mail = builder.mail;
        this.mission = builder.mission;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.ownerUserId = builder.ownerUserId;
        this.questionSet = Utils.copyList(builder.questionSet);
        this.serviceAccountId = builder.serviceAccountId;
        this.slug = builder.slug;
        this.speciality = builder.speciality;
        this.status = builder.status;
        this.subagentOf = builder.subagentOf;
        this.systemPrompt = builder.systemPrompt;
        this.tools = Utils.copyList(builder.tools);
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentResponse}.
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
        builder.allowPlatformTools = allowPlatformTools;
        builder.budgets = budgets;
        builder.context = context;
        builder.createdAt = createdAt;
        builder.dataSources = Utils.mutableList(dataSources);
        builder.decisions = decisions;
        builder.description = description;
        builder.desiredState = desiredState;
        builder.harborId = harborId;
        builder.id = id;
        builder.inference = inference;
        builder.interfaces = Utils.mutableList(interfaces);
        builder.mail = mail;
        builder.mission = mission;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.ownerUserId = ownerUserId;
        builder.questionSet = Utils.mutableList(questionSet);
        builder.serviceAccountId = serviceAccountId;
        builder.slug = slug;
        builder.speciality = speciality;
        builder.status = status;
        builder.subagentOf = subagentOf;
        builder.systemPrompt = systemPrompt;
        builder.tools = Utils.mutableList(tools);
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The chat channels may drive general <code>hfctl</code> (ADR-0058 §3).
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> allowPlatformTools() {
        return Optional.ofNullable(allowPlatformTools);
    }

    /**
     * The {@code budgets} property.
     *
     * @return the value, never null
     */
    public AiAgentBudgetsDto budgets() {
        return Utils.required(budgets, "budgets");
    }

    /**
     * The {@code context} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> context() {
        return context.asOptional();
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code data_sources} property.
     *
     * @return the value, never null
     */
    public List<AiAgentDataSourceDto> dataSources() {
        return Utils.required(dataSources, "data_sources");
    }

    /**
     * The {@code decisions} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentDecisionsDto> decisions() {
        return decisions.asOptional();
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code desired_state} property.
     *
     * @return the value, never null
     */
    public AiAgentDesiredStateDto desiredState() {
        return Utils.required(desiredState, "desired_state");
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code inference} property.
     *
     * @return the value, never null
     */
    public AiAgentInferenceDto inference() {
        return Utils.required(inference, "inference");
    }

    /**
     * The {@code interfaces} property.
     *
     * @return the value, never null
     */
    public List<String> interfaces() {
        return Utils.required(interfaces, "interfaces");
    }

    /**
     * The {@code mail} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentMailDto> mail() {
        return mail.asOptional();
    }

    /**
     * The {@code mission} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> mission() {
        return mission.asOptional();
    }

    /**
     * The {@code name} property.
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
     * The {@code owner_user_id} property.
     *
     * @return the value, never null
     */
    public String ownerUserId() {
        return Utils.required(ownerUserId, "owner_user_id");
    }

    /**
     * The {@code question_set} property.
     *
     * @return the value, never null
     */
    public List<String> questionSet() {
        return Utils.required(questionSet, "question_set");
    }

    /**
     * The {@code service_account_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> serviceAccountId() {
        return serviceAccountId.asOptional();
    }

    /**
     * This agent's URL-safe identifier: its display name, slugified.
     *
     * <p>Exposed because <code>subagent_of</code> is resolved against this value, so a caller
     * attaching a capability to this agent needs the identifier the platform will look for. The
     * alternative — re-implementing <code>slugify</code> in the caller — puts that rule in two
     * languages, and a disagreement between them leaves a capability waiting forever for a parent
     * that does not exist.
     *
     * <p>Named <code>slug</code> rather than after the object it happens to name: an external API
     * should not teach a caller the platform's internals, and the value is a slug whatever stores
     * it (review on #3485).
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
    }

    /**
     * The {@code speciality} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> speciality() {
        return speciality.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public AiAgentStatusResponse status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code subagent_of} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> subagentOf() {
        return subagentOf.asOptional();
    }

    /**
     * The {@code system_prompt} property.
     *
     * @return the value, never null
     */
    public String systemPrompt() {
        return Utils.required(systemPrompt, "system_prompt");
    }

    /**
     * The {@code tools} property.
     *
     * @return the value, never null
     */
    public List<String> tools() {
        return Utils.required(tools, "tools");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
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
        AiAgentResponse that = (AiAgentResponse) o;
        return Objects.equals(allowPlatformTools, that.allowPlatformTools)
                && Objects.equals(budgets, that.budgets)
                && Objects.equals(context, that.context)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(dataSources, that.dataSources)
                && Objects.equals(decisions, that.decisions)
                && Objects.equals(description, that.description)
                && Objects.equals(desiredState, that.desiredState)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(inference, that.inference)
                && Objects.equals(interfaces, that.interfaces)
                && Objects.equals(mail, that.mail)
                && Objects.equals(mission, that.mission)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(ownerUserId, that.ownerUserId)
                && Objects.equals(questionSet, that.questionSet)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(slug, that.slug)
                && Objects.equals(speciality, that.speciality)
                && Objects.equals(status, that.status)
                && Objects.equals(subagentOf, that.subagentOf)
                && Objects.equals(systemPrompt, that.systemPrompt)
                && Objects.equals(tools, that.tools)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowPlatformTools,
                budgets,
                context,
                createdAt,
                dataSources,
                decisions,
                description,
                desiredState,
                harborId,
                id,
                inference,
                interfaces,
                mail,
                mission,
                name,
                organizationId,
                ownerUserId,
                questionSet,
                serviceAccountId,
                slug,
                speciality,
                status,
                subagentOf,
                systemPrompt,
                tools,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentResponse{"
                + "allowPlatformTools="
                + allowPlatformTools
                + ", budgets="
                + budgets
                + ", context="
                + context
                + ", createdAt="
                + createdAt
                + ", dataSources="
                + dataSources
                + ", decisions="
                + decisions
                + ", description="
                + description
                + ", desiredState="
                + desiredState
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", inference="
                + inference
                + ", interfaces="
                + interfaces
                + ", mail="
                + mail
                + ", mission="
                + mission
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", ownerUserId="
                + ownerUserId
                + ", questionSet="
                + questionSet
                + ", serviceAccountId="
                + serviceAccountId
                + ", slug="
                + slug
                + ", speciality="
                + speciality
                + ", status="
                + status
                + ", subagentOf="
                + subagentOf
                + ", systemPrompt="
                + systemPrompt
                + ", tools="
                + tools
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentResponse}. */
    public static final class Builder {
        private Boolean allowPlatformTools;
        private AiAgentBudgetsDto budgets;
        private JsonField<String> context = JsonField.missing();
        private OffsetDateTime createdAt;
        private List<AiAgentDataSourceDto> dataSources;
        private JsonField<AiAgentDecisionsDto> decisions = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private AiAgentDesiredStateDto desiredState;
        private UUID harborId;
        private UUID id;
        private AiAgentInferenceDto inference;
        private List<String> interfaces;
        private JsonField<AiAgentMailDto> mail = JsonField.missing();
        private JsonField<String> mission = JsonField.missing();
        private String name;
        private UUID organizationId;
        private String ownerUserId;
        private List<String> questionSet;
        private JsonField<UUID> serviceAccountId = JsonField.missing();
        private String slug;
        private JsonField<String> speciality = JsonField.missing();
        private AiAgentStatusResponse status;
        private JsonField<String> subagentOf = JsonField.missing();
        private String systemPrompt;
        private List<String> tools;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The chat channels may drive general <code>hfctl</code> (ADR-0058 §3).
         *
         * @param allowPlatformTools the value
         * @return this builder
         */
        public Builder allowPlatformTools(Boolean allowPlatformTools) {
            this.allowPlatformTools = allowPlatformTools;
            return this;
        }

        /**
         * The {@code budgets} property.
         *
         * @param budgets the value
         * @return this builder
         */
        public Builder budgets(AiAgentBudgetsDto budgets) {
            this.budgets = budgets;
            return this;
        }

        /**
         * The {@code context} property.
         *
         * @param context the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder context(String context) {
            this.context = JsonField.ofNullable(context);
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code data_sources} property.
         *
         * @param dataSources the value
         * @return this builder
         */
        public Builder dataSources(List<AiAgentDataSourceDto> dataSources) {
            this.dataSources = Utils.mutableList(dataSources);
            return this;
        }

        /**
         * Adds an item to {@code data_sources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataSourcesItem(AiAgentDataSourceDto item) {
            if (this.dataSources == null) {
                this.dataSources = new ArrayList<>();
            }
            this.dataSources.add(item);
            return this;
        }

        /**
         * The {@code decisions} property.
         *
         * @param decisions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decisions(AiAgentDecisionsDto decisions) {
            this.decisions = JsonField.ofNullable(decisions);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code desired_state} property.
         *
         * @param desiredState the value
         * @return this builder
         */
        public Builder desiredState(AiAgentDesiredStateDto desiredState) {
            this.desiredState = desiredState;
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
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code inference} property.
         *
         * @param inference the value
         * @return this builder
         */
        public Builder inference(AiAgentInferenceDto inference) {
            this.inference = inference;
            return this;
        }

        /**
         * The {@code interfaces} property.
         *
         * @param interfaces the value
         * @return this builder
         */
        public Builder interfaces(List<String> interfaces) {
            this.interfaces = Utils.mutableList(interfaces);
            return this;
        }

        /**
         * Adds an item to {@code interfaces}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInterfacesItem(String item) {
            if (this.interfaces == null) {
                this.interfaces = new ArrayList<>();
            }
            this.interfaces.add(item);
            return this;
        }

        /**
         * The {@code mail} property.
         *
         * @param mail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mail(AiAgentMailDto mail) {
            this.mail = JsonField.ofNullable(mail);
            return this;
        }

        /**
         * The {@code mission} property.
         *
         * @param mission the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mission(String mission) {
            this.mission = JsonField.ofNullable(mission);
            return this;
        }

        /**
         * The {@code name} property.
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
         * The {@code owner_user_id} property.
         *
         * @param ownerUserId the value
         * @return this builder
         */
        public Builder ownerUserId(String ownerUserId) {
            this.ownerUserId = ownerUserId;
            return this;
        }

        /**
         * The {@code question_set} property.
         *
         * @param questionSet the value
         * @return this builder
         */
        public Builder questionSet(List<String> questionSet) {
            this.questionSet = Utils.mutableList(questionSet);
            return this;
        }

        /**
         * Adds an item to {@code question_set}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addQuestionSetItem(String item) {
            if (this.questionSet == null) {
                this.questionSet = new ArrayList<>();
            }
            this.questionSet.add(item);
            return this;
        }

        /**
         * The {@code service_account_id} property.
         *
         * @param serviceAccountId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = JsonField.ofNullable(serviceAccountId);
            return this;
        }

        /**
         * This agent's URL-safe identifier: its display name, slugified.
         *
         * <p>Exposed because <code>subagent_of</code> is resolved against this value, so a caller
         * attaching a capability to this agent needs the identifier the platform will look for. The
         * alternative — re-implementing <code>slugify</code> in the caller — puts that rule in two
         * languages, and a disagreement between them leaves a capability waiting forever for a
         * parent that does not exist.
         *
         * <p>Named <code>slug</code> rather than after the object it happens to name: an external
         * API should not teach a caller the platform's internals, and the value is a slug whatever
         * stores it (review on #3485).
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
            return this;
        }

        /**
         * The {@code speciality} property.
         *
         * @param speciality the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder speciality(String speciality) {
            this.speciality = JsonField.ofNullable(speciality);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(AiAgentStatusResponse status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code subagent_of} property.
         *
         * @param subagentOf the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder subagentOf(String subagentOf) {
            this.subagentOf = JsonField.ofNullable(subagentOf);
            return this;
        }

        /**
         * The {@code system_prompt} property.
         *
         * @param systemPrompt the value
         * @return this builder
         */
        public Builder systemPrompt(String systemPrompt) {
            this.systemPrompt = systemPrompt;
            return this;
        }

        /**
         * The {@code tools} property.
         *
         * @param tools the value
         * @return this builder
         */
        public Builder tools(List<String> tools) {
            this.tools = Utils.mutableList(tools);
            return this;
        }

        /**
         * Adds an item to {@code tools}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addToolsItem(String item) {
            if (this.tools == null) {
                this.tools = new ArrayList<>();
            }
            this.tools.add(item);
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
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
         * The {@code AiAgentResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentResponse build() {
            Utils.checkRequired(budgets, "budgets");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(dataSources, "data_sources");
            Utils.checkRequired(desiredState, "desired_state");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(inference, "inference");
            Utils.checkRequired(interfaces, "interfaces");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(ownerUserId, "owner_user_id");
            Utils.checkRequired(questionSet, "question_set");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(systemPrompt, "system_prompt");
            Utils.checkRequired(tools, "tools");
            Utils.checkRequired(updatedAt, "updated_at");
            return new AiAgentResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentResponse fromJson(String json) {
        return Utils.parse(json, AiAgentResponse.class);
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
