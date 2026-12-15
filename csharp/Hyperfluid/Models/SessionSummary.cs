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
/// A session row for the chat session rail. <c>title</c> is whatever opencode
/// stored at create time — for our sessions that is the agent preset name
/// (e.g. "Code Helper"), so the rail reads as a list of named conversations
/// instead of opaque ids.
/// </summary>
public sealed partial record SessionSummary
{
    /// <summary>
    /// opencode works on the session now (<c>GET /session/status</c>): the rail keeps the list fresh
    /// while one does, so a session started meanwhile outside this chat appears. Absent
    /// when idle, or when opencode's status could not be read.
    /// </summary>
    [JsonPropertyName("busy")]
    public bool? Busy { get; init; }

    /// <summary>
    /// ISO-8601 created timestamp from opencode's <c>time.created</c> (epoch ms).
    /// </summary>
    [JsonPropertyName("created_at")]
    public required string CreatedAt { get; init; }

    /// <summary>The <c>directory</c> property.</summary>
    [JsonPropertyName("directory")]
    public string? Directory { get; init; }

    /// <summary>
    /// Opencode session id (<c>ses_...</c>).
    /// </summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>
    /// Parent session id when this is a <c>task</c> sub-agent's child session
    /// (opencode's <c>parentID</c>). Lets the frontend scope prompts to a session's
    /// family and keep child sessions out of the rail.
    /// </summary>
    [JsonPropertyName("parent_id")]
    public string? ParentId { get; init; }

    /// <summary>
    /// Human title set at create time; empty if opencode had none.
    /// </summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The <c>workspace</c> property.</summary>
    [JsonPropertyName("workspace")]
    public SessionWorkspace? Workspace { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SessionSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Busy, other.Busy)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Directory, other.Directory)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(ParentId, other.ParentId)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(Workspace, other.Workspace)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Busy));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Directory));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(ParentId));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(Workspace));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
