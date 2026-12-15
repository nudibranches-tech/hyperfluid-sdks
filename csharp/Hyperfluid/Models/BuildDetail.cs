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
/// A Build as the Code tab and the test drawer show it: its tests bound to the Spec items they
/// prove, and what of its log the console keeps.
/// </summary>
public sealed partial record BuildDetail
{
    /// <summary>The <c>build</c> property.</summary>
    [JsonPropertyName("build")]
    public required BuildView Build { get; init; }

    /// <summary>
    /// What went wrong reading the Spec at the built commit (the tests then stay unbound).
    /// </summary>
    [JsonPropertyName("issues")]
    public required IReadOnlyList<string> Issues { get; init; }

    /// <summary>
    /// The items the tests' names bind to.
    /// </summary>
    [JsonPropertyName("items")]
    public required IReadOnlyList<TestedItem> Items { get; init; }

    /// <summary>
    /// How many lines the kept log has; <c>None</c> when the console kept none.
    /// </summary>
    [JsonPropertyName("log_lines")]
    public int? LogLines { get; init; }

    /// <summary>
    /// The kept log's sections; empty when the console kept no log of this Build.
    /// </summary>
    [JsonPropertyName("log_sections")]
    public required IReadOnlyList<LogSection> LogSections { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BuildDetail? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Build, other.Build)
        && global::Hyperfluid.Equality.Equal(Issues, other.Issues)
        && global::Hyperfluid.Equality.Equal(Items, other.Items)
        && global::Hyperfluid.Equality.Equal(LogLines, other.LogLines)
        && global::Hyperfluid.Equality.Equal(LogSections, other.LogSections)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Build));
        hash.Add(global::Hyperfluid.Equality.Hash(Issues));
        hash.Add(global::Hyperfluid.Equality.Hash(Items));
        hash.Add(global::Hyperfluid.Equality.Hash(LogLines));
        hash.Add(global::Hyperfluid.Equality.Hash(LogSections));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
