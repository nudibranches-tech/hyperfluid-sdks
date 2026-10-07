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
/// Partial update of a <c>ForgejoRunner</c> CR. Every field is optional; an absent
/// field leaves the current value untouched.
/// </summary>
public sealed partial record UpdateForgejoRunnerRequest
{
    /// <summary>
    /// Replacement allow-list references. An empty list detaches them all.
    /// </summary>
    [JsonPropertyName("allowlists")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Allowlists { get; init; }

    /// <summary>
    /// Replacement extra egress FQDNs. The platform registry host the console
    /// injected at creation is always kept, so an empty list leaves only that.
    /// </summary>
    [JsonPropertyName("extra_egress_fqdns")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> ExtraEgressFqdns { get; init; }

    /// <summary>The <c>flavor</c> property.</summary>
    [JsonPropertyName("flavor")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<RunnerFlavorDto?>))]
    public MaybeUnset<RunnerFlavorDto?> Flavor { get; init; }

    /// <summary>
    /// Replacement registration labels. An empty list clears them (the runner
    /// then only accepts jobs without a label constraint).
    /// </summary>
    [JsonPropertyName("labels")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Labels { get; init; }

    /// <summary>
    /// New replica count; must be at least 1.
    /// </summary>
    [JsonPropertyName("replicas")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> Replicas { get; init; }

    /// <summary>
    /// Replacement runner image. An empty string returns the runner to the
    /// platform default, which is resolved at reconcile time.
    /// </summary>
    [JsonPropertyName("runner_image")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> RunnerImage { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateForgejoRunnerRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Allowlists, other.Allowlists)
        && global::Hyperfluid.Equality.Equal(ExtraEgressFqdns, other.ExtraEgressFqdns)
        && global::Hyperfluid.Equality.Equal(Flavor, other.Flavor)
        && global::Hyperfluid.Equality.Equal(Labels, other.Labels)
        && global::Hyperfluid.Equality.Equal(Replicas, other.Replicas)
        && global::Hyperfluid.Equality.Equal(RunnerImage, other.RunnerImage)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Allowlists));
        hash.Add(global::Hyperfluid.Equality.Hash(ExtraEgressFqdns));
        hash.Add(global::Hyperfluid.Equality.Hash(Flavor));
        hash.Add(global::Hyperfluid.Equality.Hash(Labels));
        hash.Add(global::Hyperfluid.Equality.Hash(Replicas));
        hash.Add(global::Hyperfluid.Equality.Hash(RunnerImage));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
