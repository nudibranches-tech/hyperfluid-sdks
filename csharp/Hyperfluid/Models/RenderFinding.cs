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
/// One check's finding on one render (UX revision 9.5 "Checks").
/// </summary>
public sealed partial record RenderFinding
{
    /// <summary>The <c>box</c> property.</summary>
    [JsonPropertyName("box")]
    public FindingBox? Box { get; init; }

    /// <summary>
    /// <c>contrast</c>, <c>keyboard</c>, <c>tokens</c>, <c>translations</c>, <c>vocabulary</c>.
    /// </summary>
    [JsonPropertyName("check")]
    public required string Check { get; init; }

    /// <summary>The <c>message</c> property.</summary>
    [JsonPropertyName("message")]
    public required string Message { get; init; }

    /// <summary>The <c>rule</c> property.</summary>
    [JsonPropertyName("rule")]
    public string? Rule { get; init; }

    /// <summary>The <c>selector</c> property.</summary>
    [JsonPropertyName("selector")]
    public string? Selector { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RenderFinding? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Box, other.Box)
        && global::Hyperfluid.Equality.Equal(Check, other.Check)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Rule, other.Rule)
        && global::Hyperfluid.Equality.Equal(Selector, other.Selector)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Box));
        hash.Add(global::Hyperfluid.Equality.Hash(Check));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Rule));
        hash.Add(global::Hyperfluid.Equality.Hash(Selector));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
