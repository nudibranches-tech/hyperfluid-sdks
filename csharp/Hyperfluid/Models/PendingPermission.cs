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
/// One opencode permission request that is CURRENTLY pending (awaiting a user
/// decision), normalized into the same <c>{ id, sessionId, action, resources }</c>
/// shape the frontend already derives from the live <c>permission.asked</c> event
/// stream. The list endpoint returns ALL pending requests across ALL sessions
/// of the workstation (parent + <c>task</c> sub-agents) so the browser can reconcile
/// prompts it never saw on the socket (reconnect, connection gap) and so a
/// prompt is never lost.
/// </summary>
public sealed partial record PendingPermission
{
    /// <summary>
    /// The permission being requested (e.g. <c>bash</c>, <c>external_directory</c>).
    /// </summary>
    [JsonPropertyName("action")]
    public required string Action { get; init; }

    /// <summary>
    /// Opencode permission request id (<c>per_...</c>); reply via the existing
    /// <c>.../permissions/{rid}/reply</c> route.
    /// </summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>
    /// Human-readable subjects of the request: the request's <c>patterns</c> when
    /// present, else the single command / filepath from <c>metadata</c>, else empty.
    /// </summary>
    [JsonPropertyName("resources")]
    public required IReadOnlyList<string> Resources { get; init; }

    /// <summary>
    /// Opencode session id (<c>ses_...</c>) the request belongs to — parent or a
    /// <c>task</c> sub-agent's child session.
    /// </summary>
    [JsonPropertyName("session_id")]
    public required string SessionId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PendingPermission? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(SessionId, other.SessionId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
