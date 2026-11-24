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
/// Which objects a rule applies to. Absent, or with nothing set, the whole
/// bucket.
/// </summary>
public sealed partial record LifecycleFilterInput
{
    /// <summary>The <c>object_size_greater_than</c> property.</summary>
    [JsonPropertyName("object_size_greater_than")]
    public long? ObjectSizeGreaterThan { get; init; }

    /// <summary>The <c>object_size_less_than</c> property.</summary>
    [JsonPropertyName("object_size_less_than")]
    public long? ObjectSizeLessThan { get; init; }

    /// <summary>The <c>prefix</c> property.</summary>
    [JsonPropertyName("prefix")]
    public string? Prefix { get; init; }

    /// <summary>The <c>tags</c> property.</summary>
    [JsonPropertyName("tags")]
    public IReadOnlyList<BucketTagInput>? Tags { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LifecycleFilterInput? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ObjectSizeGreaterThan, other.ObjectSizeGreaterThan)
        && global::Hyperfluid.Equality.Equal(ObjectSizeLessThan, other.ObjectSizeLessThan)
        && global::Hyperfluid.Equality.Equal(Prefix, other.Prefix)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectSizeGreaterThan));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectSizeLessThan));
        hash.Add(global::Hyperfluid.Equality.Hash(Prefix));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
