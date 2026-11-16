// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AiAgentResponse</c> object.</summary>
public sealed partial record AiAgentResponse
{
    /// <summary>
    /// The chat channels may drive general <c>hfctl</c> (ADR-0058 §3).
    /// </summary>
    [JsonPropertyName("allow_platform_tools")]
    public bool? AllowPlatformTools { get; init; }

    /// <summary>The <c>budgets</c> property.</summary>
    [JsonPropertyName("budgets")]
    public required AiAgentBudgetsDto Budgets { get; init; }

    /// <summary>The <c>context</c> property.</summary>
    [JsonPropertyName("context")]
    public string? Context { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>data_sources</c> property.</summary>
    [JsonPropertyName("data_sources")]
    public required IReadOnlyList<AiAgentDataSourceDto> DataSources { get; init; }

    /// <summary>The <c>decisions</c> property.</summary>
    [JsonPropertyName("decisions")]
    public AiAgentDecisionsDto? Decisions { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>desired_state</c> property.</summary>
    [JsonPropertyName("desired_state")]
    public required AiAgentDesiredStateDto DesiredState { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>inference</c> property.</summary>
    [JsonPropertyName("inference")]
    public required AiAgentInferenceDto Inference { get; init; }

    /// <summary>The <c>interfaces</c> property.</summary>
    [JsonPropertyName("interfaces")]
    public required IReadOnlyList<string> Interfaces { get; init; }

    /// <summary>The <c>mail</c> property.</summary>
    [JsonPropertyName("mail")]
    public AiAgentMailDto? Mail { get; init; }

    /// <summary>The <c>mission</c> property.</summary>
    [JsonPropertyName("mission")]
    public string? Mission { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>owner_user_id</c> property.</summary>
    [JsonPropertyName("owner_user_id")]
    public required string OwnerUserId { get; init; }

    /// <summary>The <c>question_set</c> property.</summary>
    [JsonPropertyName("question_set")]
    public required IReadOnlyList<string> QuestionSet { get; init; }

    /// <summary>The <c>service_account_id</c> property.</summary>
    [JsonPropertyName("service_account_id")]
    public Guid? ServiceAccountId { get; init; }

    /// <summary>
    /// This agent's URL-safe identifier: its display name, slugified.
    /// </summary>
    /// <remarks>
    /// <para>
    /// Exposed because <c>subagent_of</c> is resolved against this value, so a caller
    /// attaching a capability to this agent needs the identifier the platform will look
    /// for. The alternative — re-implementing <c>slugify</c> in the caller — puts that rule in
    /// two languages, and a disagreement between them leaves a capability waiting forever
    /// for a parent that does not exist.
    /// </para>
    /// <para>
    /// Named <c>slug</c> rather than after the object it happens to name: an external API
    /// should not teach a caller the platform's internals, and the value is a slug
    /// whatever stores it (review on #3485).
    /// </para>
    /// </remarks>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The <c>speciality</c> property.</summary>
    [JsonPropertyName("speciality")]
    public string? Speciality { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required AiAgentStatusResponse Status { get; init; }

    /// <summary>The <c>subagent_of</c> property.</summary>
    [JsonPropertyName("subagent_of")]
    public string? SubagentOf { get; init; }

    /// <summary>The <c>system_prompt</c> property.</summary>
    [JsonPropertyName("system_prompt")]
    public required string SystemPrompt { get; init; }

    /// <summary>The <c>tools</c> property.</summary>
    [JsonPropertyName("tools")]
    public required IReadOnlyList<string> Tools { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllowPlatformTools, other.AllowPlatformTools)
        && global::Hyperfluid.Equality.Equal(Budgets, other.Budgets)
        && global::Hyperfluid.Equality.Equal(Context, other.Context)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DataSources, other.DataSources)
        && global::Hyperfluid.Equality.Equal(Decisions, other.Decisions)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DesiredState, other.DesiredState)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Inference, other.Inference)
        && global::Hyperfluid.Equality.Equal(Interfaces, other.Interfaces)
        && global::Hyperfluid.Equality.Equal(Mail, other.Mail)
        && global::Hyperfluid.Equality.Equal(Mission, other.Mission)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(OwnerUserId, other.OwnerUserId)
        && global::Hyperfluid.Equality.Equal(QuestionSet, other.QuestionSet)
        && global::Hyperfluid.Equality.Equal(ServiceAccountId, other.ServiceAccountId)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(Speciality, other.Speciality)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(SubagentOf, other.SubagentOf)
        && global::Hyperfluid.Equality.Equal(SystemPrompt, other.SystemPrompt)
        && global::Hyperfluid.Equality.Equal(Tools, other.Tools)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllowPlatformTools));
        hash.Add(global::Hyperfluid.Equality.Hash(Budgets));
        hash.Add(global::Hyperfluid.Equality.Hash(Context));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DataSources));
        hash.Add(global::Hyperfluid.Equality.Hash(Decisions));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DesiredState));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Inference));
        hash.Add(global::Hyperfluid.Equality.Hash(Interfaces));
        hash.Add(global::Hyperfluid.Equality.Hash(Mail));
        hash.Add(global::Hyperfluid.Equality.Hash(Mission));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerUserId));
        hash.Add(global::Hyperfluid.Equality.Hash(QuestionSet));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(Speciality));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(SubagentOf));
        hash.Add(global::Hyperfluid.Equality.Hash(SystemPrompt));
        hash.Add(global::Hyperfluid.Equality.Hash(Tools));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
