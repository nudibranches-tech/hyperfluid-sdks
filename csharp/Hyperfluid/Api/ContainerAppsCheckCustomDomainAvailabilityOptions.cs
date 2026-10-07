// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="ContainerAppsApi.CheckCustomDomainAvailabilityAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record ContainerAppsCheckCustomDomainAvailabilityOptions
{
    /// <summary>
    /// FQDN to test, e.g. <c>app.acme.com</c>. Normalised server-side.
    /// </summary>
    public required string Fqdn { get; init; }

    /// <summary>
    /// Container app the FQDN would be assigned to. When set, that app's own claim on
    /// the FQDN is not reported as a conflict, so an edit dialog can re-submit
    /// unchanged domains.
    /// </summary>
    public Guid? AppId { get; init; }
}
