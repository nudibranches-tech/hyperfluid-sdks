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

/// <summary>The <c>managed_postgre_sq_ls</c> operations, as <see cref="IHyperfluidClient.ManagedPostgreSqLs"/> exposes them; mock it in tests.</summary>
public interface IManagedPostgreSqLsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IManagedPostgreSqLsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>harbors</c> operations.</summary>
    IManagedPostgreSqLsHarborsApi Harbors { get; }

    /// <summary>The <c>managed_postgresqls</c> operations.</summary>
    IManagedPostgreSqLsManagedPostgresqlsApi ManagedPostgresqls { get; }
}

/// <summary>The <c>managed_postgre_sq_ls</c> operations, returning the status and headers of the response with its body.</summary>
public interface IManagedPostgreSqLsApiWithRawResponse
{
    /// <summary>The <c>harbors</c> operations, returning the status and headers of the response with its body.</summary>
    IManagedPostgreSqLsHarborsApiWithRawResponse Harbors { get; }

    /// <summary>The <c>managed_postgresqls</c> operations, returning the status and headers of the response with its body.</summary>
    IManagedPostgreSqLsManagedPostgresqlsApiWithRawResponse ManagedPostgresqls { get; }
}

/// <summary>The <c>managed_postgre_sq_ls</c> operations. Get it from <see cref="HyperfluidClient.ManagedPostgreSqLs"/>.</summary>
public sealed partial class ManagedPostgreSqLsApi : IManagedPostgreSqLsApi
{
    internal ManagedPostgreSqLsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Harbors = new(transport);
        ManagedPostgresqls = new(transport);
    }

    /// <inheritdoc cref="IManagedPostgreSqLsApi.WithRawResponse"/>
    public ManagedPostgreSqLsApiWithRawResponse WithRawResponse { get; }

    IManagedPostgreSqLsApiWithRawResponse IManagedPostgreSqLsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IManagedPostgreSqLsApi.Harbors"/>
    public ManagedPostgreSqLsHarborsApi Harbors { get; }

    IManagedPostgreSqLsHarborsApi IManagedPostgreSqLsApi.Harbors => Harbors;

    /// <inheritdoc cref="IManagedPostgreSqLsApi.ManagedPostgresqls"/>
    public ManagedPostgreSqLsManagedPostgresqlsApi ManagedPostgresqls { get; }

    IManagedPostgreSqLsManagedPostgresqlsApi IManagedPostgreSqLsApi.ManagedPostgresqls => ManagedPostgresqls;
}

/// <summary>The <c>managed_postgre_sq_ls</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ManagedPostgreSqLsApiWithRawResponse : IManagedPostgreSqLsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ManagedPostgreSqLsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Harbors = new(transport);
        ManagedPostgresqls = new(transport);
    }

    /// <inheritdoc cref="IManagedPostgreSqLsApiWithRawResponse.Harbors"/>
    public ManagedPostgreSqLsHarborsApiWithRawResponse Harbors { get; }

    IManagedPostgreSqLsHarborsApiWithRawResponse IManagedPostgreSqLsApiWithRawResponse.Harbors => Harbors;

    /// <inheritdoc cref="IManagedPostgreSqLsApiWithRawResponse.ManagedPostgresqls"/>
    public ManagedPostgreSqLsManagedPostgresqlsApiWithRawResponse ManagedPostgresqls { get; }

    IManagedPostgreSqLsManagedPostgresqlsApiWithRawResponse IManagedPostgreSqLsApiWithRawResponse.ManagedPostgresqls =>
        ManagedPostgresqls;
}
