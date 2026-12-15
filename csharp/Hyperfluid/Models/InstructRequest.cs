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
/// "Tell the Builder what to change".
/// </summary>
public sealed partial record InstructRequest
{
    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public ProposalKind? Kind { get; init; }

    /// <summary>The <c>scope</c> property.</summary>
    [JsonPropertyName("scope")]
    public InstructScope? Scope { get; init; }

    /// <summary>The <c>target</c> property.</summary>
    [JsonPropertyName("target")]
    public InstructTarget? Target { get; init; }

    /// <summary>The <c>text</c> property.</summary>
    [JsonPropertyName("text")]
    public required string Text { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InstructRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(Target, other.Target)
        && global::Hyperfluid.Equality.Equal(Text, other.Text)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(Target));
        hash.Add(global::Hyperfluid.Equality.Hash(Text));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
