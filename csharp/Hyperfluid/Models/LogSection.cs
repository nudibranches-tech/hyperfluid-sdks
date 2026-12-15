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
/// Where a job's output sits in the Build's kept log.
/// </summary>
public sealed partial record LogSection
{
    /// <summary>
    /// The first line (from 1) of the section.
    /// </summary>
    [JsonPropertyName("line")]
    public required int Line { get; init; }

    /// <summary>
    /// How many lines it holds.
    /// </summary>
    [JsonPropertyName("lines")]
    public required int Lines { get; init; }

    /// <summary>
    /// The Part whose tests the section holds, in a Build of several Parts.
    /// </summary>
    [JsonPropertyName("part")]
    public string? Part { get; init; }

    /// <summary>The <c>step</c> property.</summary>
    [JsonPropertyName("step")]
    public required BuildStep Step { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LogSection? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Line, other.Line)
        && global::Hyperfluid.Equality.Equal(Lines, other.Lines)
        && global::Hyperfluid.Equality.Equal(Part, other.Part)
        && global::Hyperfluid.Equality.Equal(Step, other.Step)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Line));
        hash.Add(global::Hyperfluid.Equality.Hash(Lines));
        hash.Add(global::Hyperfluid.Equality.Hash(Part));
        hash.Add(global::Hyperfluid.Equality.Hash(Step));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
