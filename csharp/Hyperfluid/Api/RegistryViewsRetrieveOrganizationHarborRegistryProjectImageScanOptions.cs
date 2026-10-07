// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="RegistryViewsApi.RetrieveOrganizationHarborRegistryProjectImageScanAsync"/>.</summary>
public sealed record RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions
{
    /// <summary>
    /// Tag or digest to scan. A <c>sha256:…</c> value is used directly; anything else
    /// is treated as a tag and resolved to its manifest digest. Defaults to
    /// <c>latest</c>.
    /// </summary>
    public string? Reference { get; init; }
}
