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
/// What the caller may do on this session.
/// </summary>
public sealed partial record CodeSessionAccessDto
{
    /// <summary>The <c>can_delete</c> property.</summary>
    [JsonPropertyName("can_delete")]
    public required bool CanDelete { get; init; }

    /// <summary>The <c>can_fork</c> property.</summary>
    [JsonPropertyName("can_fork")]
    public required bool CanFork { get; init; }

    /// <summary>
    /// Rename, share, suspend, open a pull request or a terminal.
    /// </summary>
    [JsonPropertyName("can_manage")]
    public required bool CanManage { get; init; }

    /// <summary>
    /// Prompt, answer permissions and questions, abort, compact.
    /// </summary>
    [JsonPropertyName("can_prompt")]
    public required bool CanPrompt { get; init; }

    /// <summary>
    /// Read the conversation, files and changes, and follow the events.
    /// </summary>
    [JsonPropertyName("can_read_transcript")]
    public required bool CanReadTranscript { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeSessionAccessDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CanDelete, other.CanDelete)
        && global::Hyperfluid.Equality.Equal(CanFork, other.CanFork)
        && global::Hyperfluid.Equality.Equal(CanManage, other.CanManage)
        && global::Hyperfluid.Equality.Equal(CanPrompt, other.CanPrompt)
        && global::Hyperfluid.Equality.Equal(CanReadTranscript, other.CanReadTranscript)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CanDelete));
        hash.Add(global::Hyperfluid.Equality.Hash(CanFork));
        hash.Add(global::Hyperfluid.Equality.Hash(CanManage));
        hash.Add(global::Hyperfluid.Equality.Hash(CanPrompt));
        hash.Add(global::Hyperfluid.Equality.Hash(CanReadTranscript));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
