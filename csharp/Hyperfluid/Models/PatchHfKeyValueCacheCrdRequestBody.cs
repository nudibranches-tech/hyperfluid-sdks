// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PatchHfKeyValueCacheCrdRequestBody</c> object.</summary>
public sealed partial record PatchHfKeyValueCacheCrdRequestBody
{
    /// <summary>
    /// Optional description.
    /// </summary>
    [JsonPropertyName("description")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Description { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<WorkloadEgress?>))]
    public MaybeUnset<WorkloadEgress?> Egress { get; init; }

    /// <summary>
    /// Valkey container image.
    /// </summary>
    [JsonPropertyName("image")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Image { get; init; }

    /// <summary>
    /// Valkey maxmemory setting.
    /// </summary>
    [JsonPropertyName("maxmemory")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Maxmemory { get; init; }

    /// <summary>
    /// Valkey eviction policy.
    /// </summary>
    [JsonPropertyName("maxmemory_policy")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> MaxmemoryPolicy { get; init; }

    /// <summary>
    /// Port forwarding. <c>v</c> sets <c>spec.portForward</c> to <c>v</c>
    /// (<c>false</c> is written, not dropped); absent leaves it as it is. <c>true</c> is
    /// refused with 403 <c>PORT_FORWARD_DISABLED</c> while the platform
    /// administrator keeps the <c>key_value_caches_port_forward</c> rule off.
    /// </summary>
    [JsonPropertyName("port_forward")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> PortForward { get; init; }

    /// <summary>The <c>resources</c> property.</summary>
    [JsonPropertyName("resources")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<ResourceRequirementsSpec?>))]
    public MaybeUnset<ResourceRequirementsSpec?> Resources { get; init; }

    /// <summary>
    /// User-defined tags.
    /// </summary>
    [JsonPropertyName("tags")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Tags { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PatchHfKeyValueCacheCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Image, other.Image)
        && global::Hyperfluid.Equality.Equal(Maxmemory, other.Maxmemory)
        && global::Hyperfluid.Equality.Equal(MaxmemoryPolicy, other.MaxmemoryPolicy)
        && global::Hyperfluid.Equality.Equal(PortForward, other.PortForward)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(Image));
        hash.Add(global::Hyperfluid.Equality.Hash(Maxmemory));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxmemoryPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(PortForward));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
