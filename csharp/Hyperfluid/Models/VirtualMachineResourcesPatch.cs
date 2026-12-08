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
/// The hardware a PATCH changes; an absent field keeps the spec's value.
/// </summary>
public sealed partial record VirtualMachineResourcesPatch
{
    /// <summary>
    /// Whole vCPUs, e.g. <c>"4"</c>.
    /// </summary>
    [JsonPropertyName("cpu")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Cpu { get; init; }

    /// <summary>
    /// Root disk size, e.g. <c>"80Gi"</c>; never below the size the guest booted with.
    /// </summary>
    [JsonPropertyName("disk")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Disk { get; init; }

    /// <summary>
    /// Guest memory, e.g. <c>"8Gi"</c> (<c>Ki</c>, <c>Mi</c>, <c>Gi</c>, <c>Ti</c>).
    /// </summary>
    [JsonPropertyName("memory")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Memory { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualMachineResourcesPatch? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Cpu, other.Cpu)
        && global::Hyperfluid.Equality.Equal(Disk, other.Disk)
        && global::Hyperfluid.Equality.Equal(Memory, other.Memory)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Cpu));
        hash.Add(global::Hyperfluid.Equality.Hash(Disk));
        hash.Add(global::Hyperfluid.Equality.Hash(Memory));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
