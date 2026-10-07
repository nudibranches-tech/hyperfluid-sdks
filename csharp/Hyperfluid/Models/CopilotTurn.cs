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
/// One prior exchange, replayed to the model so iteration has context
/// ("add the same for 2025") without the client resending full widgets
/// (issue #2955).
/// </summary>
public sealed partial record CopilotTurn
{
    /// <summary>The <c>content</c> property.</summary>
    [JsonPropertyName("content")]
    public required string Content { get; init; }

    /// <summary>
    /// "user" or "assistant".
    /// </summary>
    [JsonPropertyName("role")]
    public required string Role { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CopilotTurn? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Content, other.Content)
        && global::Hyperfluid.Equality.Equal(Role, other.Role)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Content));
        hash.Add(global::Hyperfluid.Equality.Hash(Role));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
