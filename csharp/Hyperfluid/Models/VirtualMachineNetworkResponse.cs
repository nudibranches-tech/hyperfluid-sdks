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
/// The network surface of a virtual machine.
/// </summary>
public sealed partial record VirtualMachineNetworkResponse
{
    /// <summary>
    /// ClusterIP of the Service, once it is applied.
    /// </summary>
    [JsonPropertyName("cluster_ip")]
    public string? ClusterIp { get; init; }

    /// <summary>
    /// The ports the VM declares. Empty means none is declared: nothing in the
    /// environment is promised to reach the VM.
    /// </summary>
    [JsonPropertyName("ports")]
    public required IReadOnlyList<VirtualMachinePortDto> Ports { get; init; }

    /// <summary>
    /// In-cluster DNS name of the Service, stable across restarts. Absent until
    /// the operator has reported it.
    /// </summary>
    [JsonPropertyName("service_host")]
    public string? ServiceHost { get; init; }

    /// <summary>
    /// Name of the ClusterIP Service in front of the VM (<c>vm-&lt;name&gt;</c>); absent
    /// when the VM name is too long to name one.
    /// </summary>
    [JsonPropertyName("service_name")]
    public string? ServiceName { get; init; }

    /// <summary>The <c>service_state</c> property.</summary>
    [JsonPropertyName("service_state")]
    public required VirtualMachineServiceState ServiceState { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualMachineNetworkResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClusterIp, other.ClusterIp)
        && global::Hyperfluid.Equality.Equal(Ports, other.Ports)
        && global::Hyperfluid.Equality.Equal(ServiceHost, other.ServiceHost)
        && global::Hyperfluid.Equality.Equal(ServiceName, other.ServiceName)
        && global::Hyperfluid.Equality.Equal(ServiceState, other.ServiceState)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClusterIp));
        hash.Add(global::Hyperfluid.Equality.Hash(Ports));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceHost));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceName));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceState));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
