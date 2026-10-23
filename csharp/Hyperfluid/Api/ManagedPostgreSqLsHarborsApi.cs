// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization.Metadata;
using System.Threading;
using System.Threading.Tasks;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>The <c>managed_postgre_sq_ls.harbors</c> operations, as <see cref="IManagedPostgreSqLsApi.Harbors"/> exposes them; mock it in tests.</summary>
public interface IManagedPostgreSqLsHarborsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IManagedPostgreSqLsHarborsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>managed_postgresqls</c> operations.</summary>
    IManagedPostgreSqLsHarborsManagedPostgresqlsApi ManagedPostgresqls { get; }
}

/// <summary>The <c>managed_postgre_sq_ls.harbors</c> operations, returning the status and headers of the response with its body.</summary>
public interface IManagedPostgreSqLsHarborsApiWithRawResponse
{
    /// <summary>The <c>managed_postgresqls</c> operations, returning the status and headers of the response with its body.</summary>
    IManagedPostgreSqLsHarborsManagedPostgresqlsApiWithRawResponse ManagedPostgresqls { get; }
}

/// <summary>The <c>managed_postgre_sq_ls.harbors</c> operations. Get it from <see cref="ManagedPostgreSqLsApi.Harbors"/>.</summary>
public sealed partial class ManagedPostgreSqLsHarborsApi : IManagedPostgreSqLsHarborsApi
{
    internal ManagedPostgreSqLsHarborsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        ManagedPostgresqls = new(transport);
    }

    /// <inheritdoc cref="IManagedPostgreSqLsHarborsApi.WithRawResponse"/>
    public ManagedPostgreSqLsHarborsApiWithRawResponse WithRawResponse { get; }

    IManagedPostgreSqLsHarborsApiWithRawResponse IManagedPostgreSqLsHarborsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IManagedPostgreSqLsHarborsApi.ManagedPostgresqls"/>
    public ManagedPostgreSqLsHarborsManagedPostgresqlsApi ManagedPostgresqls { get; }

    IManagedPostgreSqLsHarborsManagedPostgresqlsApi IManagedPostgreSqLsHarborsApi.ManagedPostgresqls =>
        ManagedPostgresqls;
}

/// <summary>The <c>managed_postgre_sq_ls.harbors</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ManagedPostgreSqLsHarborsApiWithRawResponse : IManagedPostgreSqLsHarborsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ManagedPostgreSqLsHarborsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        ManagedPostgresqls = new(transport);
    }

    /// <inheritdoc cref="IManagedPostgreSqLsHarborsApiWithRawResponse.ManagedPostgresqls"/>
    public ManagedPostgreSqLsHarborsManagedPostgresqlsApiWithRawResponse ManagedPostgresqls { get; }

    IManagedPostgreSqLsHarborsManagedPostgresqlsApiWithRawResponse IManagedPostgreSqLsHarborsApiWithRawResponse.ManagedPostgresqls =>
        ManagedPostgresqls;
}
