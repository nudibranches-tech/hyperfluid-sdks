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
/// The live draft of a Change (owner decision 2026-11-30): the app the Builder runs in its Code
/// session while it works, framed through the session's preview
/// (<c>POST …/code/sessions/{id}/preview-authorize/{port}</c>, which only the session's owner, the
/// person who started the run, may open). Labelled a draft: only Staging and Production run images
/// the platform built.
/// </summary>
public sealed partial record DraftPreview
{
    /// <summary>
    /// The caller's Builder session of the Change: the Code session of their active run.
    /// </summary>
    [JsonPropertyName("code_session_id")]
    public required Guid CodeSessionId { get; init; }

    /// <summary>
    /// The port of the product's entry part (<c>yggdrasil.yaml</c>, the first <c>web</c> part): where the
    /// Builder keeps the app running.
    /// </summary>
    [JsonPropertyName("port")]
    public required int Port { get; init; }

    /// <summary>
    /// The session's sandbox runs: the port can be asked whether it listens yet.
    /// </summary>
    [JsonPropertyName("ready")]
    public required bool Ready { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DraftPreview? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CodeSessionId, other.CodeSessionId)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CodeSessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
