// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Audit payload for a request made of the agent inside a dev workstation.
/// </summary>
/// <remarks>
/// The prompt is stored verbatim. Unlike terminal input there is no echo to
/// correlate and no password prompt to protect against: this text was typed
/// into a chat box and sent to a third-party model, so recording it discloses
/// nothing to the organization that the model provider was not already given.
/// </remarks>
public sealed partial record WorkstationAgentRequestLog
{
    /// <summary>
    /// opencode agent/mode the turn ran under (<c>build</c>, <c>plan</c>…).
    /// </summary>
    [JsonPropertyName("agent")]
    public string? Agent { get; init; }

    /// <summary>
    /// Images attached to the turn. The count is audit signal; the bytes are
    /// never recorded, since a screenshot store is not what was asked for and
    /// would dwarf everything else in the table.
    /// </summary>
    [JsonPropertyName("attachment_count")]
    public required int AttachmentCount { get; init; }

    /// <summary>
    /// What the user asked, truncated to [<c>MAX_RECORDED_PROMPT_CHARS</c>].
    /// </summary>
    [JsonPropertyName("content")]
    public required string Content { get; init; }

    /// <summary>The <c>content_truncated</c> property.</summary>
    [JsonPropertyName("content_truncated")]
    public required bool ContentTruncated { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required AgentRequestKind Kind { get; init; }

    /// <summary>
    /// <c>providerID/modelID</c> the turn was sent to.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>
    /// Also <c>resource_id</c>, so the audit-log API's existing
    /// <c>event-&gt;'data'-&gt;&gt;'resource_id'</c> filter reaches these rows.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>
    /// opencode session the turn belongs to. <c>None</c> for a request that is not
    /// session-scoped.
    /// </summary>
    [JsonPropertyName("session_id")]
    public string? SessionId { get; init; }

    /// <summary>The <c>workstation_id</c> property.</summary>
    [JsonPropertyName("workstation_id")]
    public required Guid WorkstationId { get; init; }

    /// <summary>The <c>workstation_name</c> property.</summary>
    [JsonPropertyName("workstation_name")]
    public required string WorkstationName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WorkstationAgentRequestLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Agent, other.Agent)
        && global::Hyperfluid.Equality.Equal(AttachmentCount, other.AttachmentCount)
        && global::Hyperfluid.Equality.Equal(Content, other.Content)
        && global::Hyperfluid.Equality.Equal(ContentTruncated, other.ContentTruncated)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(SessionId, other.SessionId)
        && global::Hyperfluid.Equality.Equal(WorkstationId, other.WorkstationId)
        && global::Hyperfluid.Equality.Equal(WorkstationName, other.WorkstationName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Agent));
        hash.Add(global::Hyperfluid.Equality.Hash(AttachmentCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Content));
        hash.Add(global::Hyperfluid.Equality.Hash(ContentTruncated));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkstationId));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkstationName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
