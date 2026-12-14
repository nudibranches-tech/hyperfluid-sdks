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
/// A state of a Screen: how it is reached, its renders, its test and its findings.
/// </summary>
public sealed partial record DesignState
{
    /// <summary>
    /// The Role it is seen as.
    /// </summary>
    [JsonPropertyName("as")]
    public string? As { get; init; }

    /// <summary>The <c>fail</c> property.</summary>
    [JsonPropertyName("fail")]
    public string? Fail { get; init; }

    /// <summary>The <c>findings</c> property.</summary>
    [JsonPropertyName("findings")]
    public required IReadOnlyList<DesignFinding> Findings { get; init; }

    /// <summary>The <c>given</c> property.</summary>
    [JsonPropertyName("given")]
    public string? Given { get; init; }

    /// <summary>
    /// One per width the Screen renders at, widest first.
    /// </summary>
    [JsonPropertyName("renders")]
    public required IReadOnlyList<DesignRender> Renders { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required string State { get; init; }

    /// <summary>The <c>test</c> property.</summary>
    [JsonPropertyName("test")]
    public ScreenTest? Test { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DesignState? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(As, other.As)
        && global::Hyperfluid.Equality.Equal(Fail, other.Fail)
        && global::Hyperfluid.Equality.Equal(Findings, other.Findings)
        && global::Hyperfluid.Equality.Equal(Given, other.Given)
        && global::Hyperfluid.Equality.Equal(Renders, other.Renders)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(Test, other.Test)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(As));
        hash.Add(global::Hyperfluid.Equality.Hash(Fail));
        hash.Add(global::Hyperfluid.Equality.Hash(Findings));
        hash.Add(global::Hyperfluid.Equality.Hash(Given));
        hash.Add(global::Hyperfluid.Equality.Hash(Renders));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(Test));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
