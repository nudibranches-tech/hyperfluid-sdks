// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="VolumeBackupsApi.ListOrganizationHarborVolumeRestoresAsync"/>.</summary>
public sealed record VolumeBackupsListOrganizationHarborVolumeRestoresOptions
{
    /// <summary>The <c>consumer_kind</c> query parameter.</summary>
    public VolumeBackupSourceKind? ConsumerKind { get; init; }

    /// <summary>The <c>consumer_name</c> query parameter.</summary>
    public string? ConsumerName { get; init; }
}
