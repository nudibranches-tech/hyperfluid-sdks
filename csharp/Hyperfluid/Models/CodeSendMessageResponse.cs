// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CodeSendMessageResponse</c> object.</summary>
public sealed partial record CodeSendMessageResponse
{
    /// <summary>
    /// The message is pending in the session's queue, not in the transcript
    /// yet: the agent is running a turn and reads it at its next step, or it
    /// waits for the end of the turn (a slash command, a change of model or
    /// agent) or for the sandbox (asleep or starting; the request also woke
    /// it).
    /// </summary>
    [JsonPropertyName("queued")]
    public required bool Queued { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeSendMessageResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Queued, other.Queued)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Queued));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
