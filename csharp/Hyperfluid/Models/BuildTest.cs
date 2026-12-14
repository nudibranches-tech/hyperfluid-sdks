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
/// One test the <c>test</c> command ran. <c>item_keys</c> are the Spec items its name binds it to
/// (<c>test_e9_…</c> proves the Example <c>e9</c>, <c>test_r5_…</c> the Rule <c>r5</c>), resolved through the Spec
/// at the built commit when the Build is read.
/// </summary>
public sealed partial record BuildTest
{
    /// <summary>
    /// How long it ran, when the report says (<c>--durations</c>).
    /// </summary>
    [JsonPropertyName("duration_ms")]
    public long? DurationMs { get; init; }

    /// <summary>The <c>item_keys</c> property.</summary>
    [JsonPropertyName("item_keys")]
    public IReadOnlyList<string>? ItemKeys { get; init; }

    /// <summary>
    /// The line (from 1) of the Build's kept log that reports it.
    /// </summary>
    [JsonPropertyName("log_line")]
    public int? LogLine { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// What the report printed about it (the traceback and assertion of a failure), cut to
    /// [<c>TEST_OUTPUT_MAX</c>].
    /// </summary>
    [JsonPropertyName("output")]
    public string? Output { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required BuildTestState State { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BuildTest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DurationMs, other.DurationMs)
        && global::Hyperfluid.Equality.Equal(ItemKeys, other.ItemKeys)
        && global::Hyperfluid.Equality.Equal(LogLine, other.LogLine)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Output, other.Output)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DurationMs));
        hash.Add(global::Hyperfluid.Equality.Hash(ItemKeys));
        hash.Add(global::Hyperfluid.Equality.Hash(LogLine));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Output));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
